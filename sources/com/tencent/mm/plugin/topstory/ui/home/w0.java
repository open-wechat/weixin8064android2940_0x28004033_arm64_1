package com.tencent.mm.plugin.topstory.ui.home;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import pp2.ka;

/* loaded from: classes9.dex */
public class w0 implements ea.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f165113d;

    public w0(j jVar) {
        this.f165113d = jVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    @Override // ea.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void W1(ea.i r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.topstory.ui.home.w0.W1(ea.i):void");
    }

    @Override // ea.c
    public void j1(ea.i iVar) throws JSONException, Resources.NotFoundException {
        this.f165113d.v(iVar, false);
    }

    @Override // ea.c
    public void m2(ea.i iVar) {
        j jVar = this.f165113d;
        Iterator it = ((ArrayList) jVar.f165017q).iterator();
        while (it.hasNext()) {
            o94.y yVar = (o94.y) it.next();
            if (yVar.f317472m.equals(iVar)) {
                jVar.K = yVar.f317461b;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "tab unselected, " + yVar.f317460a, null);
                yVar.f317474o.setTextColor(jVar.f165004d.getResources().getColor(R.color.a9_));
                if (h94.b0.k(yVar.f317461b)) {
                    BaseMvvmActivity activity = jVar.f165004d;
                    kotlin.jvm.internal.o.g(activity, "activity");
                    ((d1) d05.z.f207384a.a(activity).a(d1.class)).getClass();
                    com.tencent.mm.plugin.finder.megavideo.topstory.flow.i0 i0Var = ((xe2.f) ((ka) bv4.n0.c(ka.class))).f422872f;
                    if (i0Var != null) {
                        i0Var.f114018o = false;
                        we2.u0.f391426a.m("Finder.MegaVideo.TopStoryMegaVideoUICProxy", "unselect");
                        com.tencent.mm.plugin.finder.megavideo.topstory.flow.j jVar2 = i0Var.f114014h;
                        if (jVar2 != null) {
                            jVar2.d();
                        }
                        we2.q qVar = i0Var.f114017n;
                        if (qVar != null) {
                            qVar.c();
                        }
                        we2.q qVar2 = i0Var.f114017n;
                        if (qVar2 != null) {
                            qVar2.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }
}
