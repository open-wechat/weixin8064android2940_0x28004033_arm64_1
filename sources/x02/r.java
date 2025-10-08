package x02;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.ob;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import d05.z;
import java.util.ArrayList;
import vz1.d2;

/* loaded from: classes13.dex */
public final class r extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public boolean f419177d;

    /* renamed from: e, reason: collision with root package name */
    public a12.j f419178e;

    /* renamed from: f, reason: collision with root package name */
    public di5.l f419179f;

    /* renamed from: g, reason: collision with root package name */
    public int f419180g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f419179f = o.f419173d;
        this.f419180g = -1;
    }

    public final void B3(boolean z16) {
        a12.j jVar = this.f419178e;
        if (jVar != null) {
            jVar.b(z16);
        } else {
            kotlin.jvm.internal.o.o("mMoreFooter");
            throw null;
        }
    }

    public final void C3() {
        a12.j jVar = this.f419178e;
        if (jVar == null) {
            kotlin.jvm.internal.o.o("mMoreFooter");
            throw null;
        }
        jVar.c();
        this.f419177d = false;
        this.f419179f.invoke(16);
    }

    public final d D3() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(d.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (d) c1VarA;
    }

    public final void E3(int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(D3().F3());
        ob.f(getContext(), "", arrayList, false);
        if (i16 == 4106) {
            this.f419179f.invoke(5);
        } else {
            this.f419179f.invoke(7);
        }
    }

    public final void F3(Intent intent, int i16) {
        String stringExtra = intent != null ? intent.getStringExtra("custom_send_text") : null;
        String stringExtra2 = intent != null ? intent.getStringExtra("Select_Conv_User") : null;
        m2.j("MicroMsg.FavFinderFilterUI", "[handleResultTransmitSuccess] customText = " + stringExtra + ", toUsers = " + stringExtra2, null);
        if (i16 != 4106) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(D3().F3());
            ob.b(getContext(), arrayList, stringExtra, stringExtra2, "MicroMsg.FavFinderFilterUI");
            this.f419179f.invoke(8);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        if (this.f419180g == -1) {
            this.f419179f.invoke(5);
            return;
        }
        d2 d2VarC3 = D3().C3(this.f419180g);
        if (d2VarC3 == null) {
            this.f419179f.invoke(5);
            return;
        }
        arrayList2.add(d2VarC3);
        ob.b(getContext(), arrayList2, stringExtra, stringExtra2, "MicroMsg.FavFinderFilterUI");
        this.f419179f.invoke(6);
    }

    public final void G3(View view, int i16, long j16, int[] touchLoc) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(touchLoc, "touchLoc");
        o55.r rVar = new o55.r(getContext(), view);
        rVar.C = true;
        d2 d2VarC3 = D3().C3(i16);
        if (d2VarC3 == null) {
            return;
        }
        rVar.f316751y = new p(d2VarC3, this);
        this.f419180g = i16;
        rVar.f316750x = new q(this);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i17 = iArr[0];
        rVar.n((i17 + view.getWidth()) / 2, iArr[1]);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.FavFinderFilterUI", "onActivityResult requestCode: %d, resultCode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i17 != -1) {
            if (i16 == 4105) {
                E3(i16);
                return;
            } else {
                if (i16 != 4106) {
                    return;
                }
                E3(i16);
                return;
            }
        }
        if (i16 == 4105) {
            F3(intent, i16);
        } else {
            if (i16 != 4106) {
                return;
            }
            F3(intent, i16);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        a12.j jVar = new a12.j();
        this.f419178e = jVar;
        jVar.a(findViewById(R.id.du7));
        a12.j jVar2 = this.f419178e;
        if (jVar2 != null) {
            jVar2.f468i = new n(this);
        } else {
            kotlin.jvm.internal.o.o("mMoreFooter");
            throw null;
        }
    }
}
