package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.magicbrush.plugin.emoji.ui.MEHolderView;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class dr extends UIComponent implements fk0.e {

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f126139d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f126140e;

    /* renamed from: f, reason: collision with root package name */
    public int f126141f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f126142g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f126143h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f126144i;

    /* renamed from: m, reason: collision with root package name */
    public MEHolderView f126145m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126139d = new ConcurrentHashMap();
        this.f126140e = new ArrayList();
    }

    public final void B3() {
        if (this.f126142g) {
            return;
        }
        MEHolderView mEHolderView = (MEHolderView) getActivity().findViewById(R.id.qyf);
        this.f126145m = mEHolderView;
        if (mEHolderView == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMagicEmojiUIC", "no holder:".concat(getActivity().getClass().getSimpleName()), null);
            return;
        }
        yt1.f fVar = (yt1.f) ((fk0.f) bv4.n0.c(fk0.f.class));
        synchronized (fVar) {
            af0.c.b("MagicFinderEmojiService", "createBiz", new Object[0]);
            if (fVar.f439351d != null) {
                af0.c.a("MagicFinderEmojiService", "has created", new Object[0]);
            } else {
                yt1.e eVar = new yt1.e(this);
                fVar.f439351d = eVar;
                eVar.M();
            }
        }
        this.f126142g = true;
    }

    public final void C3() {
        if (this.f126142g) {
            yt1.f fVar = (yt1.f) ((fk0.f) bv4.n0.c(fk0.f.class));
            synchronized (fVar) {
                af0.c.b("MagicFinderEmojiService", "destroyBiz", new Object[0]);
                yt1.e eVar = fVar.f439351d;
                if (eVar != null) {
                    j23.e0 e0Var = eVar.f221844f;
                    if (e0Var != null) {
                        ((p23.r0) e0Var).n();
                    }
                    b43.q qVar = eVar.f221845g;
                    if (qVar != null) {
                        qVar.b();
                    }
                    eVar.f221844f = null;
                    eVar.f221845g = null;
                }
                fVar.f439351d = null;
            }
            this.f126140e.clear();
            this.f126142g = false;
        }
    }

    public final String D3(long j16) {
        return getActivity().getClass().getSimpleName() + '-' + j16;
    }

    public final void E3(View view, String emojiKey, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(emojiKey, "emojiKey");
        if (!this.f126142g) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMagicEmojiUIC", "not create:".concat(getActivity().getClass().getSimpleName()), null);
            return;
        }
        String strD3 = D3(j16);
        if (this.f126139d.containsKey(strD3) && z16) {
            return;
        }
        ah0.v.V(new ar(strD3, this, view, emojiKey, z16));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f126141f = com.tencent.mm.ui.nk.i(getActivity(), -1);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f126139d.clear();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        if (this.f126143h) {
            C3();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (this.f126143h) {
            B3();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f126139d = new ConcurrentHashMap();
        this.f126140e = new ArrayList();
    }
}
