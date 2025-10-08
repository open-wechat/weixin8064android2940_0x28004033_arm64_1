package jg1;

import com.tencent.mm.autogen.mmdata.rpt.BackupReportErrorStruct;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f279785d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f279786e;

    public a(d dVar, r4 r4Var, int i16) {
        this.f279785d = r4Var;
        this.f279786e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        r4 r4Var = this.f279785d;
        String string = r4Var.getString("MMKV_BACKUP_ERROR_CACHE", "");
        if (x8.K0(string)) {
            BackupReportErrorStruct backupReportErrorStruct = new BackupReportErrorStruct();
            backupReportErrorStruct.f52674f = this.f279786e;
            backupReportErrorStruct.k();
        } else {
            new BackupReportErrorStruct(string).k();
            r4Var.A("MMKV_BACKUP_ERROR_CACHE", "");
        }
        r4Var.C("MMKV_BACKUP_NEED_REPORT", false);
    }
}
