package com.tencent.midas.comm;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import com.tencent.midas.comm.log.APLogFileInfo;
import com.tencent.midas.comm.log.processor.APLogEncryptor;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.io.File;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class APLogInfo {
    public static final String LOG_TAG = "MidasComm<Log>";
    public static final int LOG_VERSION_CODE = 45;
    public static final String LOG_VERSION_NAME = "1.3.4";
    private String logCallbackClassName;
    private Context context = null;
    private String logTag = "Midas";
    private boolean logEnable = true;
    private String logPath = "";
    private boolean hasWritePermission = false;
    private String pkgName = "";
    private String processName = "";
    private boolean writeLog = true;
    private boolean printLog = false;
    private boolean compressLog = true;
    private boolean encryptLog = true;
    private boolean autoFlush = true;

    private void initLogPath() {
        try {
            Context context = this.context;
            StringBuilder sb6 = new StringBuilder("midas");
            String str = File.separator;
            sb6.append(str);
            sb6.append("log");
            sb6.append(str);
            File externalFilesDir = context.getExternalFilesDir(sb6.toString());
            this.logPath = externalFilesDir == null ? "" : externalFilesDir.getPath();
        } catch (Throwable th6) {
            th6.getMessage();
        }
    }

    private void initPermission() {
        this.hasWritePermission = this.context.getPackageManager().checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", this.pkgName) == 0;
    }

    private void initPkgName() {
        Context context = this.context;
        if (context == null) {
            return;
        }
        try {
            this.pkgName = context.getPackageManager().getPackageInfo(this.context.getApplicationContext().getPackageName(), 0).packageName;
        } catch (Throwable th6) {
            th6.toString();
        }
    }

    private void initProcessName() {
        try {
            int iMyPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) this.context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            if (activityManager != null) {
                Iterator<ActivityManager.RunningAppProcessInfo> it = activityManager.getRunningAppProcesses().iterator();
                while (true) {
                    if (it.hasNext()) {
                        ActivityManager.RunningAppProcessInfo next = it.next();
                        if (next.pid == iMyPid) {
                            String[] strArrSplit = next.processName.split(":");
                            if (strArrSplit.length > 1) {
                                this.processName = strArrSplit[1];
                            } else {
                                this.processName = "";
                            }
                        }
                    }
                }
            }
        } catch (Throwable th6) {
            th6.toString();
        }
    }

    private void setPrintLog(boolean z16) {
        this.printLog = z16;
    }

    private void setWriteLog(boolean z16) {
        this.writeLog = z16;
    }

    public Context getContext() {
        return this.context;
    }

    public String getLogCallbackClassName() {
        return this.logCallbackClassName;
    }

    public String getLogPath() {
        return this.logPath;
    }

    public String getLogTag() {
        return this.logTag;
    }

    public String getPkgName() {
        return this.pkgName;
    }

    public String getProcessName() {
        return this.processName;
    }

    public void init() {
        if (this.context == null) {
            return;
        }
        initPkgName();
        initLogPath();
    }

    public boolean isAutoFlush() {
        return this.autoFlush;
    }

    public boolean isCompressLog() {
        return this.compressLog;
    }

    public boolean isEncryptLog() {
        return this.encryptLog;
    }

    public boolean isHasWritePermission() {
        return this.hasWritePermission;
    }

    public boolean isLogEnable() {
        return this.logEnable;
    }

    public boolean isPrintLog() {
        return this.printLog;
    }

    public boolean isWriteLog() {
        try {
            if ((this.context.getExternalFilesDir(null).getFreeSpace() / 1024) / 1024 < 500) {
                return false;
            }
            return this.writeLog;
        } catch (Throwable unused) {
            return false;
        }
    }

    public void setAutoFlush(boolean z16) {
        this.autoFlush = z16;
    }

    public void setCompressLog(boolean z16) {
        this.compressLog = z16;
    }

    public void setContext(Context context) {
        this.context = context.getApplicationContext();
    }

    public void setEncryptKey(String str) {
        APLogEncryptor.setEncryptKey(str);
    }

    public void setEncryptLog(boolean z16) {
        this.encryptLog = z16;
    }

    public void setEncryptProtocolVersion(byte b16) {
        APLogEncryptor.setProtocolVersion(b16);
    }

    public void setLogCallbackClassName(String str) {
        this.logCallbackClassName = str;
    }

    public void setLogEnable(boolean z16) {
        this.logEnable = z16;
    }

    public void setLogFileKeepDays(int i16) {
        APLogFileUtil.maxLogKeepDays = i16;
    }

    public void setLogFileNum(int i16) {
        APLogFileUtil.maxLogFileNum = i16;
    }

    public void setLogFileSizeMB(int i16) {
        APLogFileUtil.maxLogFileSizeMB = i16;
    }

    public void setLogParamFromServer(String str) {
        setLogWrite(str);
    }

    public void setLogPath(String str) {
        this.logPath = str;
    }

    public void setLogTag(String str) {
        this.logTag = str;
    }

    public void setLogWrite(String str) {
        int iIntValue;
        try {
            iIntValue = Integer.valueOf(str).intValue();
        } catch (Throwable unused) {
            iIntValue = 3;
        }
        setPrintLog((iIntValue & 1) == 1);
        setWriteLog((iIntValue & 2) == 2);
    }

    public boolean shouldPrintLog() {
        return this.logEnable || this.printLog || APLogFileUtil.isDebugMode(APLogFileInfo.dirName);
    }
}
