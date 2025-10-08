package uu4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.SmileyInfo;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class b0 extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f376113e = {l0.getCreateSQLs(SmileyInfo.F, "SmileyInfo")};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f376114f = {"key", "cnValue", "qqValue", "enValue", "twValue", "thValue", "eggIndex", DownloadInfo.FILENAME};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f376115d;

    public b0(i0 i0Var) {
        super(i0Var, SmileyInfo.F, "SmileyInfo", null);
        this.f376115d = i0Var;
    }

    public boolean x0(ArrayList arrayList) {
        long jB;
        xu4.a0 a0Var;
        if (arrayList == null || arrayList.size() <= 0) {
            m2.j("MicroMsg.emoji.NewSmileyInfoStorage", "insertSmileyInfoList failed. list is null.", null);
            return false;
        }
        i0 i0Var = this.f376115d;
        if (i0Var instanceof xu4.a0) {
            a0Var = (xu4.a0) i0Var;
            jB = a0Var.b(Thread.currentThread().getId());
        } else {
            jB = -1;
            a0Var = null;
        }
        i0Var.delete("SmileyInfo", null, null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            insert((SmileyInfo) it.next());
        }
        return (a0Var != null ? a0Var.h(jB) : -1) >= 0;
    }
}
