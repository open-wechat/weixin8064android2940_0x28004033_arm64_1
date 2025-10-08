package com.tencent.wcdb.core;

import com.tencent.wcdb.base.CppObject;
import com.tencent.wcdb.base.Value;
import com.tencent.wcdb.base.WCDBException;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.winq.Expression;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class Database extends HandleORMOperation {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final long DictDefaultMatchValue = Long.MAX_VALUE;
    public static String OperationInfoKeyHandleCount = "HandleCount";
    public static String OperationInfoKeyIndexCount = "IndexCount";
    public static String OperationInfoKeyOpenCPUTime = "OpenCPUTime";
    public static String OperationInfoKeyOpenTime = "OpenTime";
    public static String OperationInfoKeySchemaUsage = "SchemaUsage";
    public static String OperationInfoKeyTableCount = "TableCount";
    public static String OperationInfoKeyTriggerCount = "TriggerCount";

    /* renamed from: com.tencent.wcdb.core.Database$1 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tencent$wcdb$core$Database$ConfigPriority;

        static {
            int[] iArr = new int[ConfigPriority.values().length];
            $SwitchMap$com$tencent$wcdb$core$Database$ConfigPriority = iArr;
            try {
                iArr[ConfigPriority.low.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$core$Database$ConfigPriority[ConfigPriority.high.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$core$Database$ConfigPriority[ConfigPriority.highest.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface BackupFilter {
        boolean tableShouldBeBackup(String str);
    }

    public interface BusyTracer {
        void onTrace(long j16, String str, long j17, String str2);
    }

    public enum CipherVersion {
        defaultVersion,
        version1,
        version2,
        version3,
        version4
    }

    public interface CloseCallBack {
        void onClose();
    }

    public interface CompressionFilter {
        void filterCompress(CompressionInfo compressionInfo);
    }

    public static class CompressionInfo {
        private long cppInfo;
        public String table;

        public CompressionInfo(long j16, String str) {
            this.cppInfo = j16;
            this.table = str;
        }

        public <T> void addZSTDDictCompress(Field<T> field, byte b16) {
            Database.addZSTDDictCompress(this.cppInfo, CppObject.get((CppObject) field), b16);
        }

        public <T> void addZSTDMultiDictCompress(Field<T> field, Field<T> field2, Map<Long, Byte> map) {
            long[] jArr = new long[map.size()];
            byte[] bArr = new byte[map.size()];
            int i16 = 0;
            for (Map.Entry<Long, Byte> entry : map.entrySet()) {
                jArr[i16] = entry.getKey().longValue();
                bArr[i16] = entry.getValue().byteValue();
                i16++;
            }
            Database.addZSTDMultiDictCompress(this.cppInfo, CppObject.get((CppObject) field), CppObject.get((CppObject) field2), jArr, bArr);
        }

        public <T> void addZSTDNormalCompress(Field<T> field) {
            Database.addZSTDNormalCompress(this.cppInfo, CppObject.get((CppObject) field));
        }

        public <T> void enableReplaceCompression() {
            Database.enableReplaceCompression(this.cppInfo);
        }
    }

    public interface CompressionNotification {
        void onCompressed(Database database, String str);
    }

    public interface Config {
        void onInvocation(Handle handle);
    }

    public enum ConfigPriority {
        low,
        default_,
        high,
        highest
    }

    public interface CorruptionNotification {
        void onCorrupted(Database database);
    }

    public interface ExceptionTracer {
        void onTrace(WCDBException wCDBException);
    }

    public interface MigrationFilter {
        void filterMigrate(MigrationInfo migrationInfo);
    }

    public static class MigrationInfo {
        public Expression filterCondition;
        public String sourceTable;
        public String table;
    }

    public interface MigrationNotification {
        void onMigrated(Database database, MigrationInfo migrationInfo);
    }

    public enum Operation {
        Create,
        SetTag,
        OpenHandle
    }

    public interface OperationTracer {
        void onTrace(Database database, Operation operation, HashMap<String, Value> map);
    }

    public static class PerformanceInfo {
        public long costInNanoseconds;
        public int indexPageReadCount;
        public int indexPageWriteCount;
        public int overflowPageReadCount;
        public int overflowPageWriteCount;
        public int tablePageReadCount;
        public int tablePageWriteCount;
    }

    public interface PerformanceTracer {
        void onTrace(long j16, String str, long j17, String str2, PerformanceInfo performanceInfo);
    }

    public interface ProgressMonitor {
        boolean onProgressUpdate(double d16, double d17);
    }

    public interface SQLTracer {
        void onTrace(long j16, String str, long j17, String str2, String str3);
    }

    private Database() {
    }

    private static native void addAuxiliaryFunction(long j16, String str);

    private static native void addMigrationSource(long j16, String str, byte[] bArr, MigrationFilter migrationFilter);

    private static native void addTokenizer(long j16, String str);

    public static native void addZSTDDictCompress(long j16, long j17, byte b16);

    public static native void addZSTDMultiDictCompress(long j16, long j17, long j18, long[] jArr, byte[] bArr);

    public static native void addZSTDNormalCompress(long j16, long j17);

    private static native boolean backup(long j16);

    private static native void blockade(long j16);

    private static native boolean canOpen(long j16);

    private static native boolean checkIfCorrupted(long j16);

    private static native boolean checkIfIsAlreadyCorrupted(long j16);

    private static boolean checkTableShouldBeBackup(BackupFilter backupFilter, String str) {
        return backupFilter.tableShouldBeBackup(str);
    }

    private static native void close(long j16, CloseCallBack closeCallBack);

    public static void configPinyinDict(Map<String, List<String>> map) {
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        if (strArr.length == 0) {
            return;
        }
        String[][] strArr2 = new String[strArr.length][];
        for (int i16 = 0; i16 < strArr.length; i16++) {
            List<String> list = map.get(strArr[i16]);
            if (list != null) {
                strArr2[i16] = (String[]) list.toArray(new String[0]);
            }
        }
        configPinyinDict(strArr, strArr2);
    }

    private static native void configPinyinDict(String[] strArr, String[][] strArr2);

    public static void configTraditionalChineseDict(Map<String, String> map) {
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        if (strArr.length == 0) {
            return;
        }
        String[] strArr2 = new String[strArr.length];
        for (int i16 = 0; i16 < strArr.length; i16++) {
            strArr2[i16] = map.get(strArr[i16]);
        }
        configTraditionalChineseDict(strArr, strArr2);
    }

    private static native void configTraditionalChineseDict(String[] strArr, String[] strArr2);

    private static native boolean containDepositedFiles(long j16);

    private static native long createDatabase(String str, boolean z16, boolean z17);

    public static Database createInMemoryDatabase() {
        long jCreateDatabase = createDatabase("", false, true);
        Database database = new Database();
        database.cppObj = jCreateDatabase;
        return database;
    }

    private static WCDBException createThreadedException() {
        return WCDBException.createException(getThreadedError());
    }

    private static native boolean deposit(long j16);

    private static native void disableCompressNewData(long j16, boolean z16);

    private static native void enableAutoBackup(long j16, boolean z16);

    private static native void enableAutoCompression(long j16, boolean z16);

    private static native void enableAutoMigration(long j16, boolean z16);

    private static native void enableAutoVacuum(long j16, boolean z16);

    private static native void enableLiteMode(long j16, boolean z16);

    public static native void enableReplaceCompression(long j16);

    private static native void enumerateInfo(HashMap<String, Value> map, long j16);

    private static native void filterBackup(long j16, BackupFilter backupFilter);

    private static void filterCompress(CompressionFilter compressionFilter, long j16, String str) {
        compressionFilter.filterCompress(new CompressionInfo(j16, str));
    }

    private static void filterMigrate(MigrationFilter migrationFilter, long j16, long j17, String str) {
        MigrationInfo migrationInfo = new MigrationInfo();
        migrationInfo.table = str;
        migrationFilter.filterMigrate(migrationInfo);
        setMigrationInfo(j16, j17, migrationInfo.sourceTable, CppObject.get((CppObject) migrationInfo.filterCondition));
    }

    private static native long getError(long j16);

    private static native long getFileSize(long j16);

    public static native long getHandle(long j16, boolean z16);

    private static native int getNumberOfAliveHandle(long j16);

    private static native String getPath(long j16);

    private static native List<String> getPaths(long j16);

    private static native long getTag(long j16);

    private static native long getThreadedError();

    public static native void globalTraceBusy(BusyTracer busyTracer, double d16);

    public static native void globalTraceDatabaseOperation(OperationTracer operationTracer);

    public static native void globalTraceException(ExceptionTracer exceptionTracer);

    public static native void globalTracePerformance(PerformanceTracer performanceTracer);

    public static native void globalTraceSQL(SQLTracer sQLTracer);

    private static native boolean incrementalVacuum(long j16, int i16);

    private static native boolean isBlockaded(long j16);

    private static native boolean isCompressed(long j16);

    private static native boolean isMigrated(long j16);

    private static native boolean isOpened(long j16);

    private static native boolean moveFile(long j16, String str);

    private static native boolean nativeRegisterDict(byte[] bArr, byte b16);

    private static void onBusyTrace(BusyTracer busyTracer, long j16, String str, long j17, String str2) {
        busyTracer.onTrace(j16, str, j17, str2);
    }

    private static void onClose(CloseCallBack closeCallBack) {
        closeCallBack.onClose();
    }

    private static boolean onConfig(long j16, Config config) {
        try {
            config.onInvocation(new Handle(j16, (Database) null));
            return true;
        } catch (WCDBException unused) {
            return false;
        }
    }

    private static void onCorrupted(CorruptionNotification corruptionNotification, long j16) {
        Database database = new Database();
        database.cppObj = j16;
        corruptionNotification.onCorrupted(database);
    }

    private static void onEnumerateInfo(HashMap<String, Value> map, String str, int i16, long j16, double d16, String str2) {
        if (i16 == 3) {
            map.put(str, new Value(j16));
        } else if (i16 == 5) {
            map.put(str, new Value(d16));
        } else if (i16 == 6) {
            map.put(str, new Value(str2));
        }
    }

    private static boolean onProgressUpdate(ProgressMonitor progressMonitor, double d16, double d17) {
        return progressMonitor.onProgressUpdate(d16, d17);
    }

    private static void onTableCompressed(CompressionNotification compressionNotification, long j16, String str) {
        Database database = new Database();
        database.cppObj = j16;
        compressionNotification.onCompressed(database, str);
    }

    private static void onTableMigrated(MigrationNotification migrationNotification, long j16, String str, String str2) {
        MigrationInfo migrationInfo;
        Database database = new Database();
        database.cppObj = j16;
        if (str == null || str.length() <= 0) {
            migrationInfo = null;
        } else {
            migrationInfo = new MigrationInfo();
            migrationInfo.table = str;
            migrationInfo.sourceTable = str2;
        }
        migrationNotification.onMigrated(database, migrationInfo);
    }

    private static void onTraceException(ExceptionTracer exceptionTracer, long j16) {
        exceptionTracer.onTrace(WCDBException.createException(j16));
    }

    private static void onTraceOperation(OperationTracer operationTracer, long j16, int i16, long j17) {
        Database database = new Database();
        database.cppObj = j16;
        Operation operation = Operation.Create;
        if (i16 == 1) {
            operation = Operation.SetTag;
        } else if (i16 == 2) {
            operation = Operation.OpenHandle;
        }
        HashMap<String, Value> map = new HashMap<>();
        enumerateInfo(map, j17);
        operationTracer.onTrace(database, operation, map);
    }

    private static void onTracePerformance(PerformanceTracer performanceTracer, long j16, String str, long j17, String str2, long j18, int[] iArr) {
        PerformanceInfo performanceInfo;
        if (iArr == null || iArr.length != 6) {
            performanceInfo = null;
        } else {
            performanceInfo = new PerformanceInfo();
            performanceInfo.tablePageReadCount = iArr[0];
            performanceInfo.tablePageWriteCount = iArr[1];
            performanceInfo.indexPageReadCount = iArr[2];
            performanceInfo.indexPageWriteCount = iArr[3];
            performanceInfo.overflowPageReadCount = iArr[4];
            performanceInfo.overflowPageWriteCount = iArr[5];
            performanceInfo.costInNanoseconds = j18;
        }
        performanceTracer.onTrace(j16, str, j17, str2, performanceInfo);
    }

    private static void onTraceSQL(SQLTracer sQLTracer, long j16, String str, long j17, String str2, String str3) {
        sQLTracer.onTrace(j16, str, j17, str2, str3);
    }

    private static native boolean passiveCheckpoint(long j16);

    private static native void purge(long j16);

    public static native void purgeAll();

    public static void registerDict(byte[] bArr, byte b16) {
        if (!nativeRegisterDict(bArr, b16)) {
            throw createThreadedException();
        }
    }

    public static native void releaseSQLiteMemory(int i16);

    private static native boolean removeDepositedFiles(long j16);

    private static native boolean removeFiles(long j16);

    private static native double retrieve(long j16, ProgressMonitor progressMonitor);

    private static native boolean rollbackCompression(long j16, ProgressMonitor progressMonitor);

    private static native void setAutoCheckpointEnable(long j16, boolean z16);

    public static native void setAutoCheckpointMinFrames(int i16);

    private static native void setCipherKey(long j16, byte[] bArr, int i16, int i17);

    private static native void setCompression(long j16, CompressionFilter compressionFilter);

    private static native void setConfig(long j16, String str, Config config, Config config2, int i16);

    private static native void setDefaultCipherVersion(int i16);

    public static void setDefaultCipherVersion(CipherVersion cipherVersion) {
        setDefaultCipherVersion(cipherVersion.ordinal());
    }

    private static native void setFullSQLTraceEnable(long j16, boolean z16);

    private static native void setMigrationInfo(long j16, long j17, String str, long j18);

    private static native void setNotificationWhenCompressed(long j16, CompressionNotification compressionNotification);

    private static native void setNotificationWhenCorrupted(long j16, CorruptionNotification corruptionNotification);

    private static native void setNotificationWhenMigrated(long j16, MigrationNotification migrationNotification);

    public static native void setSoftHeapLimit(long j16);

    private static native void setTag(long j16, long j17);

    private static native boolean stepCompression(long j16);

    private static native boolean stepMigration(long j16);

    private static native void traceException(long j16, ExceptionTracer exceptionTracer);

    private static native void tracePerformance(long j16, PerformanceTracer performanceTracer);

    private static native void traceSQL(long j16, SQLTracer sQLTracer);

    private static native byte[] trainDict(String[] strArr, byte b16);

    private static native byte[] trainDict(byte[][] bArr, byte b16);

    public static byte[] trainDictWithData(List<byte[]> list, byte b16) {
        byte[] bArrTrainDict = trainDict((byte[][]) list.toArray(new byte[0][]), b16);
        if (bArrTrainDict == null || bArrTrainDict.length == 0) {
            throw createThreadedException();
        }
        return bArrTrainDict;
    }

    public static byte[] trainDictWithString(List<String> list, byte b16) {
        byte[] bArrTrainDict = trainDict((String[]) list.toArray(new String[0]), b16);
        if (bArrTrainDict == null || bArrTrainDict.length == 0) {
            throw createThreadedException();
        }
        return bArrTrainDict;
    }

    private static native boolean truncateCheckpoint(long j16);

    private static native void unblockade(long j16);

    private static native boolean vacuum(long j16, ProgressMonitor progressMonitor);

    public void addAuxiliaryFunction(String str) {
        addAuxiliaryFunction(this.cppObj, str);
    }

    public void addMigrationSource(String str, byte[] bArr, MigrationFilter migrationFilter) {
        addMigrationSource(this.cppObj, str, bArr, migrationFilter);
    }

    public void addTokenizer(String str) {
        addTokenizer(this.cppObj, str);
    }

    @Override // com.tencent.wcdb.core.HandleOperation
    public boolean autoInvalidateHandle() {
        return true;
    }

    public void backup() {
        if (!backup(this.cppObj)) {
            throw createException();
        }
    }

    public void blockade() {
        blockade(this.cppObj);
    }

    public boolean canOpen() {
        return canOpen(this.cppObj);
    }

    public boolean checkIfCorrupted() {
        return checkIfCorrupted(this.cppObj);
    }

    public boolean checkIfIsAlreadyCorrupted() {
        return checkIfIsAlreadyCorrupted(this.cppObj);
    }

    public void close(CloseCallBack closeCallBack) {
        long j16 = this.cppObj;
        if (j16 != 0) {
            close(j16, closeCallBack);
        }
    }

    public boolean containDepositedFiles() {
        return containDepositedFiles(this.cppObj);
    }

    public WCDBException createException() {
        return WCDBException.createException(getError(this.cppObj));
    }

    public void deposit() {
        if (!deposit(this.cppObj)) {
            throw createException();
        }
    }

    public void disableCompressNewData(boolean z16) {
        disableCompressNewData(this.cppObj, z16);
    }

    public void enableAutoBackup(boolean z16) {
        enableAutoBackup(this.cppObj, z16);
    }

    public void enableAutoCompression(boolean z16) {
        enableAutoCompression(this.cppObj, z16);
    }

    public void enableAutoMigration(boolean z16) {
        enableAutoMigration(this.cppObj, z16);
    }

    public void enableAutoVacuum(boolean z16) {
        enableAutoVacuum(this.cppObj, z16);
    }

    public void enableLiteMode(boolean z16) {
        enableLiteMode(this.cppObj, z16);
    }

    public void filterBackup(BackupFilter backupFilter) {
        filterBackup(this.cppObj, backupFilter);
    }

    @Override // com.tencent.wcdb.core.HandleORMOperation
    public Database getDatabase() {
        return this;
    }

    public long getFileSize() {
        long fileSize = getFileSize(this.cppObj);
        if (fileSize >= 0) {
            return fileSize;
        }
        throw createException();
    }

    public Handle getHandle() {
        return new Handle(this, false);
    }

    public int getNumberOfAliveHandle() {
        return getNumberOfAliveHandle(this.cppObj);
    }

    public String getPath() {
        return getPath(this.cppObj);
    }

    public List<String> getPaths() {
        return getPaths(this.cppObj);
    }

    public long getTag() {
        return getTag(this.cppObj);
    }

    public void incrementalVacuum(int i16) {
        if (!incrementalVacuum(this.cppObj, i16)) {
            throw createException();
        }
    }

    public boolean isBlockaded() {
        return isBlockaded(this.cppObj);
    }

    public boolean isCompressed() {
        return isCompressed(this.cppObj);
    }

    public boolean isMigrated() {
        return isMigrated(this.cppObj);
    }

    public boolean isOpened() {
        return isOpened(this.cppObj);
    }

    public void moveFile(String str) {
        if (!moveFile(this.cppObj, str)) {
            throw createException();
        }
    }

    public void passiveCheckpoint() {
        if (!passiveCheckpoint(this.cppObj)) {
            throw createException();
        }
    }

    public void purge() {
        purge(this.cppObj);
    }

    public void removeDepositedFiles() {
        if (!removeDepositedFiles(this.cppObj)) {
            throw createException();
        }
    }

    public void removeFiles() {
        if (!removeFiles(this.cppObj)) {
            throw createException();
        }
    }

    public double retrieve(ProgressMonitor progressMonitor) {
        double dRetrieve = retrieve(this.cppObj, progressMonitor);
        if (dRetrieve >= 0.0d) {
            return dRetrieve;
        }
        throw createException();
    }

    public void rollbackCompression(ProgressMonitor progressMonitor) {
        if (!rollbackCompression(this.cppObj, progressMonitor)) {
            throw createException();
        }
    }

    public void setAutoCheckpointEnable(boolean z16) {
        setAutoCheckpointEnable(this.cppObj, z16);
    }

    public void setCipherKey(byte[] bArr, int i16, CipherVersion cipherVersion) {
        setCipherKey(this.cppObj, bArr, i16, cipherVersion.ordinal());
    }

    public void setCompression(CompressionFilter compressionFilter) {
        setCompression(this.cppObj, compressionFilter);
    }

    public void setConfig(String str, Config config, Config config2, ConfigPriority configPriority) {
        int i16 = AnonymousClass1.$SwitchMap$com$tencent$wcdb$core$Database$ConfigPriority[configPriority.ordinal()];
        setConfig(this.cppObj, str, config, config2, i16 != 1 ? i16 != 2 ? i16 != 3 ? 0 : Integer.MIN_VALUE : -100 : 100);
    }

    public void setFullSQLTraceEnable(boolean z16) {
        setFullSQLTraceEnable(this.cppObj, z16);
    }

    public void setNotificationWhenCompressed(CompressionNotification compressionNotification) {
        setNotificationWhenCompressed(this.cppObj, compressionNotification);
    }

    public void setNotificationWhenCorrupted(CorruptionNotification corruptionNotification) {
        setNotificationWhenCorrupted(this.cppObj, corruptionNotification);
    }

    public void setNotificationWhenMigrated(MigrationNotification migrationNotification) {
        setNotificationWhenMigrated(this.cppObj, migrationNotification);
    }

    public void setTag(long j16) {
        setTag(this.cppObj, j16);
    }

    public void stepCompression() {
        if (!stepCompression(this.cppObj)) {
            throw createException();
        }
    }

    public void stepMigration() {
        if (!stepMigration(this.cppObj)) {
            throw createException();
        }
    }

    public void traceException(ExceptionTracer exceptionTracer) {
        traceException(this.cppObj, exceptionTracer);
    }

    public void tracePerformance(PerformanceTracer performanceTracer) {
        tracePerformance(this.cppObj, performanceTracer);
    }

    public void traceSQL(SQLTracer sQLTracer) {
        traceSQL(this.cppObj, sQLTracer);
    }

    public void truncateCheckpoint() {
        if (!truncateCheckpoint(this.cppObj)) {
            throw createException();
        }
    }

    public void unblockade() {
        unblockade(this.cppObj);
    }

    public void vacuum(ProgressMonitor progressMonitor) {
        if (!vacuum(this.cppObj, progressMonitor)) {
            throw createException();
        }
    }

    public Database(String str) {
        this.cppObj = createDatabase(str, false, false);
    }

    public void addMigrationSource(String str, MigrationFilter migrationFilter) {
        addMigrationSource(str, null, migrationFilter);
    }

    @Override // com.tencent.wcdb.core.HandleOperation
    public Handle getHandle(boolean z16) {
        return new Handle(this, z16);
    }

    public void setCipherKey(byte[] bArr, int i16) {
        setCipherKey(bArr, i16, CipherVersion.defaultVersion);
    }

    public void close() {
        close(this.cppObj, null);
    }

    public void setCipherKey(byte[] bArr) {
        setCipherKey(bArr, 4096);
    }

    public void setConfig(String str, Config config, ConfigPriority configPriority) {
        setConfig(str, config, null, configPriority);
    }

    public Database(String str, boolean z16) {
        this.cppObj = createDatabase(str, z16, false);
    }

    public void setConfig(String str, Config config) {
        setConfig(str, config, ConfigPriority.default_);
    }
}
