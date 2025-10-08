package ds1;

import android.database.Cursor;
import com.tencent.wcdb.repair.RepairKit;
import com.tencent.youtu.sdkkitframework.common.StateEvent;

/* loaded from: classes10.dex */
public class j implements RepairKit.Callback {

    /* renamed from: a */
    public int f215792a = 0;

    /* renamed from: b */
    public int f215793b = 0;

    /* renamed from: c */
    public boolean f215794c = false;

    /* renamed from: d */
    public final /* synthetic */ int[] f215795d;

    /* renamed from: e */
    public final /* synthetic */ i f215796e;

    public j(i iVar, int[] iArr) {
        this.f215796e = iVar;
        this.f215795d = iArr;
    }

    @Override // com.tencent.wcdb.repair.RepairKit.Callback
    public int onProgress(String str, int i16, Cursor cursor) {
        int i17 = this.f215792a;
        i iVar = this.f215796e;
        if (i17 == 0) {
            if (!str.equalsIgnoreCase(StateEvent.Name.MESSAGE)) {
                return 0;
            }
            this.f215792a = i16;
        } else if (i17 != i16) {
            if (!this.f215794c) {
                this.f215794c = true;
                iVar.publishProgress(3);
            }
            return 0;
        }
        int i18 = this.f215793b;
        this.f215793b = i18 + 1;
        if (i18 % 1000 == 0) {
            iVar.publishProgress(2, Integer.valueOf(this.f215793b - 1), Integer.valueOf(iVar.f215760q));
        }
        int[] iArr = this.f215795d;
        iArr[0] = iArr[0] + 1;
        return 0;
    }
}
