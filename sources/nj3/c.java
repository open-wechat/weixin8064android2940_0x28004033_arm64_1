package nj3;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import fj3.u;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public abstract class c implements d {

    /* renamed from: d */
    public final Context f311867d;

    /* renamed from: e */
    public final int f311868e;

    /* renamed from: f */
    public u f311869f;

    /* renamed from: g */
    public final String f311870g;

    public c(Context context, int i16) {
        o.g(context, "context");
        this.f311867d = context;
        this.f311868e = i16;
        this.f311870g = "MicroMsg.AbsMusicPickerDrawer";
    }

    public gj3.c a() {
        Context context = this.f311867d;
        return new gj3.b(context, context.getResources().getColor(R.color.UN_BW_0_Alpha_0_5));
    }

    public abstract void b();

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public boolean isShow() {
        u uVar = this.f311869f;
        return uVar != null && uVar.isDrawerOpen;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public boolean onBackPress() throws Resources.NotFoundException {
        if (!isShow()) {
            return false;
        }
        m2.j(this.f311870g, "closeDrawer: ", null);
        u uVar = this.f311869f;
        if (uVar != null) {
            MMCustomDraggableLayout.a(uVar, false, 1, null);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setShow(boolean z16) throws Resources.NotFoundException {
        String str = this.f311870g;
        if (!z16) {
            m2.j(str, "closeDrawer: ", null);
            u uVar = this.f311869f;
            if (uVar != null) {
                MMCustomDraggableLayout.a(uVar, false, 1, null);
                return;
            }
            return;
        }
        StringBuilder sb6 = new StringBuilder("openDrawerWithCheck: ");
        sb6.append(this.f311869f == null);
        m2.j(str, sb6.toString(), null);
        u uVar2 = this.f311869f;
        if (uVar2 == null && uVar2 == null) {
            m2.j(str, "checkDrawerCreate: ", null);
            Context context = this.f311867d;
            int iK = is4.a.k(context) + oj.p(context);
            int i16 = this.f311868e;
            float f16 = i16 > 0 ? i16 : iK * 0.75f;
            o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            View viewFindViewById = ((MMActivity) context).findViewById(android.R.id.content);
            o.e(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
            gj3.h hVar = new gj3.h(this.f311867d, 0, 0, 0, false, 30, null);
            fj3.f fVar = new fj3.f();
            fVar.f229798a = f16;
            fVar.f229799b = hVar;
            h hVar2 = (h) this;
            fVar.f229800c = new gj3.d(hVar2.d());
            fVar.a(new f(hVar2));
            fVar.f229801d = a();
            ((ArrayList) fVar.f229804g).add(new a(hVar, this));
            u uVarB = fVar.b((ViewGroup) viewFindViewById);
            this.f311869f = uVarB;
            uVarB.setOnDrawerDetach(b.f311866d);
            b();
        }
        m2.j(str, "openDrawer: ", null);
        u uVar3 = this.f311869f;
        if (uVar3 != null) {
            uVar3.l(-uVar3.edgeAttached, false);
        }
    }
}
