package com.tenpay.tsm;

import com.tenpay.tsm.TSMTypes;
import com.tenpay.utils.SMUtilsV2;

/* loaded from: classes15.dex */
public class TSMStorage {
    public static boolean checkSM2PriKey(String str) throws TSMException {
        int iTSMStorageCheckSM2PriKey = SMUtilsV2.TSMStorageCheckSM2PriKey(str);
        if (iTSMStorageCheckSM2PriKey == 0) {
            return iTSMStorageCheckSM2PriKey == 0;
        }
        if (iTSMStorageCheckSM2PriKey == -60012) {
            return false;
        }
        throw new TSMException(iTSMStorageCheckSM2PriKey);
    }

    public static boolean checkSM2PubKey(String str) throws TSMException {
        int iTSMStorageCheckSM2PubKey = SMUtilsV2.TSMStorageCheckSM2PubKey(str);
        if (iTSMStorageCheckSM2PubKey == 0) {
            return iTSMStorageCheckSM2PubKey == 0;
        }
        if (iTSMStorageCheckSM2PubKey == -60012) {
            return false;
        }
        throw new TSMException(iTSMStorageCheckSM2PubKey);
    }

    public static boolean checkSM4Key(String str) throws TSMException {
        int iTSMStorageCheckSM4Key = SMUtilsV2.TSMStorageCheckSM4Key(str);
        if (iTSMStorageCheckSM4Key == 0) {
            return iTSMStorageCheckSM4Key == 0;
        }
        if (iTSMStorageCheckSM4Key == -60012) {
            return false;
        }
        throw new TSMException(iTSMStorageCheckSM4Key);
    }

    public static void deleteSM2PriKey(String str) throws TSMException {
        int iTSMStorageDeleteSM2PriKey = SMUtilsV2.TSMStorageDeleteSM2PriKey(str);
        if (iTSMStorageDeleteSM2PriKey != 0) {
            throw new TSMException(iTSMStorageDeleteSM2PriKey);
        }
    }

    public static void deleteSM2PubKey(String str) throws TSMException {
        int iTSMStorageDeleteSM2PubKey = SMUtilsV2.TSMStorageDeleteSM2PubKey(str);
        if (iTSMStorageDeleteSM2PubKey != 0) {
            throw new TSMException(iTSMStorageDeleteSM2PubKey);
        }
    }

    public static void deleteSM4Key(String str) throws TSMException {
        int iTSMStorageDeleteSM4Key = SMUtilsV2.TSMStorageDeleteSM4Key(str);
        if (iTSMStorageDeleteSM4Key != 0) {
            throw new TSMException(iTSMStorageDeleteSM4Key);
        }
    }

    public static String[] exportSM2PriKey(String str, TSMTypes.TSMStorageSM2KeyFormat tSMStorageSM2KeyFormat) throws TSMException {
        String[] strArr = new String[1];
        String[] strArr2 = new String[1];
        int iTSMStorageExportSM2PriKey = SMUtilsV2.TSMStorageExportSM2PriKey(str, tSMStorageSM2KeyFormat.ordinal(), strArr, strArr2);
        if (iTSMStorageExportSM2PriKey == 0) {
            return new String[]{strArr[0], strArr2[0]};
        }
        if (iTSMStorageExportSM2PriKey == -60012) {
            return null;
        }
        throw new TSMException(iTSMStorageExportSM2PriKey);
    }

    public static String exportSM2PubKey(String str, TSMTypes.TSMStorageSM2KeyFormat tSMStorageSM2KeyFormat) throws TSMException {
        String[] strArr = new String[1];
        int iTSMStorageExportSM2PubKey = SMUtilsV2.TSMStorageExportSM2PubKey(str, tSMStorageSM2KeyFormat.ordinal(), strArr);
        if (iTSMStorageExportSM2PubKey == 0) {
            return strArr[0];
        }
        if (iTSMStorageExportSM2PubKey == -60012) {
            return null;
        }
        throw new TSMException(iTSMStorageExportSM2PubKey);
    }

    public static byte[] exportSM4Key(String str) throws TSMException {
        byte[][] bArr = new byte[1][];
        int iTSMStorageExportSM4Key = SMUtilsV2.TSMStorageExportSM4Key(str, bArr);
        if (iTSMStorageExportSM4Key == 0) {
            return bArr[0];
        }
        if (iTSMStorageExportSM4Key == -60012) {
            return null;
        }
        throw new TSMException(iTSMStorageExportSM4Key);
    }

    public static boolean generateSM2KeyPair(String str) throws TSMException {
        int iTSMStorageGenerateSM2KeyPair = SMUtilsV2.TSMStorageGenerateSM2KeyPair(str);
        if (iTSMStorageGenerateSM2KeyPair == 0) {
            return true;
        }
        throw new TSMException(iTSMStorageGenerateSM2KeyPair);
    }

    public static boolean generateSM4Key(String str) throws TSMException {
        int iTSMStorageGenerateSM4Key = SMUtilsV2.TSMStorageGenerateSM4Key(str);
        if (iTSMStorageGenerateSM4Key == 0) {
            return true;
        }
        throw new TSMException(iTSMStorageGenerateSM4Key);
    }

    public static void importSM2PriKey(String str, String str2, TSMTypes.TSMStorageSM2KeyFormat tSMStorageSM2KeyFormat) throws TSMException {
        int iTSMStorageImportSM2PriKey = SMUtilsV2.TSMStorageImportSM2PriKey(str, str2, tSMStorageSM2KeyFormat.ordinal());
        if (iTSMStorageImportSM2PriKey != 0) {
            throw new TSMException(iTSMStorageImportSM2PriKey);
        }
    }

    public static void importSM2PubKey(String str, String str2, TSMTypes.TSMStorageSM2KeyFormat tSMStorageSM2KeyFormat) throws TSMException {
        int iTSMStorageImportSM2PubKey = SMUtilsV2.TSMStorageImportSM2PubKey(str, str2, tSMStorageSM2KeyFormat.ordinal());
        if (iTSMStorageImportSM2PubKey != 0) {
            throw new TSMException(iTSMStorageImportSM2PubKey);
        }
    }

    public static void importSM4Key(String str, byte[] bArr) throws TSMException {
        int iTSMStorageImportSM4Key = SMUtilsV2.TSMStorageImportSM4Key(str, bArr);
        if (iTSMStorageImportSM4Key != 0) {
            throw new TSMException(iTSMStorageImportSM4Key);
        }
    }

    public static void init(String str, String str2, String str3) throws TSMException {
        int iTSMStorageInit = SMUtilsV2.TSMStorageInit(str, str2, str3);
        if (iTSMStorageInit != 0) {
            throw new TSMException(iTSMStorageInit);
        }
    }

    public static void updateSM2PriKey(String str, String str2, TSMTypes.TSMStorageSM2KeyFormat tSMStorageSM2KeyFormat) throws TSMException {
        int iTSMStorageUpdateSM2PriKey = SMUtilsV2.TSMStorageUpdateSM2PriKey(str, str2, tSMStorageSM2KeyFormat.ordinal());
        if (iTSMStorageUpdateSM2PriKey != 0) {
            throw new TSMException(iTSMStorageUpdateSM2PriKey);
        }
    }

    public static void updateSM2PubKey(String str, String str2, TSMTypes.TSMStorageSM2KeyFormat tSMStorageSM2KeyFormat) throws TSMException {
        int iTSMStorageUpdateSM2PubKey = SMUtilsV2.TSMStorageUpdateSM2PubKey(str, str2, tSMStorageSM2KeyFormat.ordinal());
        if (iTSMStorageUpdateSM2PubKey != 0) {
            throw new TSMException(iTSMStorageUpdateSM2PubKey);
        }
    }

    public static void updateSM4Key(String str, byte[] bArr) throws TSMException {
        int iTSMStorageUpdateSM4Key = SMUtilsV2.TSMStorageUpdateSM4Key(str, bArr);
        if (iTSMStorageUpdateSM4Key != 0) {
            throw new TSMException(iTSMStorageUpdateSM4Key);
        }
    }
}
