package b45;

import java.util.ArrayList;

/* loaded from: classes7.dex */
public class v0 implements es2.x {

    /* renamed from: d */
    public final /* synthetic */ w0 f12393d;

    public v0(w0 w0Var) {
        this.f12393d = w0Var;
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        int i16 = uVar.f233128c;
        w0 w0Var = this.f12393d;
        if (i16 == 0) {
            w0Var.f12424q = uVar;
        } else {
            w0Var.f12424q = null;
        }
        if (uVar.f233130e.size() == 0) {
            fs2.w wVar = new fs2.w();
            wVar.f233145e = "no_result\u200b";
            ArrayList arrayList = new ArrayList();
            uVar.f233130e = arrayList;
            arrayList.add(wVar);
        }
        w0Var.h();
        w0Var.notifyDataSetChanged();
        w0Var.f194091i.d4(uVar.f233126a.f233111c, uVar.f233130e.size(), true);
    }
}
