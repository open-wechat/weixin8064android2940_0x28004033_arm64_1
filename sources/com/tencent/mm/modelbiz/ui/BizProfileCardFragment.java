package com.tencent.mm.modelbiz.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bu0.v0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponentFragment;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wechat.mm.biz.b;
import eu0.f;
import eu0.g;
import hl.e;
import ie0.a;
import ij0.i;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import sv.n;
import xj.k;
import xj.l;
import xj.m;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/modelbiz/ui/BizProfileCardFragment;", "Lcom/tencent/mm/ui/component/UIComponentFragment;", "plugin-biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class BizProfileCardFragment extends UIComponentFragment {

    /* renamed from: n, reason: collision with root package name */
    public b f66750n;

    /* renamed from: o, reason: collision with root package name */
    public e f66751o;

    public BizProfileCardFragment(b acctResp) {
        o.g(acctResp, "acctResp");
        this.f66750n = acctResp;
    }

    public static final void W(BizProfileCardFragment bizProfileCardFragment, boolean z16) throws JSONException {
        Context context = bizProfileCardFragment.getContext();
        if (context == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("draftScene", "personalCenter");
        jSONObject.put("publishScene", "mineTab");
        if (z16) {
            l lVar = m.f424055e;
            jSONObject.put("mpPublishAction", 1);
            jSONObject.put("draftType", 2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1396);
            jSONObject2.put("sceneNote", "3");
            jSONObject.put("weAppParam", jSONObject2);
        } else {
            l lVar2 = m.f424055e;
            jSONObject.put("mpPublishAction", 3);
            jSONObject.put("draftType", 1);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1396);
            jSONObject3.put("sceneNote", "2");
            jSONObject.put("weAppParam", jSONObject3);
        }
        k kVar = (k) n0.c(k.class);
        f fVar = new f();
        n nVar = (n) kVar;
        nVar.getClass();
        nVar.aa(context, jSONObject, null, fVar);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return null;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        a.a("com/tencent/mm/modelbiz/ui/BizProfileCardFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleFocused", "()V", this);
        super.T();
        a.h(this, "com/tencent/mm/modelbiz/ui/BizProfileCardFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleFocused", "()V");
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public void U() {
        a.a("com/tencent/mm/modelbiz/ui/BizProfileCardFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleUnFocused", "()V", this);
        super.U();
        a.h(this, "com/tencent/mm/modelbiz/ui/BizProfileCardFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleUnFocused", "()V");
    }

    public final void X(int i16) {
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        fVar.f270477k = true;
        i iVarA = fVar.a();
        fj0.a aVar = fj0.e.f229622b;
        String headimgurl = this.f66750n.f203052h;
        o.f(headimgurl, "headimgurl");
        e eVar = this.f66751o;
        if (eVar == null) {
            o.o("binding");
            throw null;
        }
        if (eVar.f262576g == null) {
            eVar.f262576g = (ImageView) eVar.f262570a.findViewById(R.id.sfn);
        }
        ImageView imageView = eVar.f262576g;
        o.f(imageView, "getBizAvatarIv(...)");
        aVar.c(headimgurl, imageView, iVarA);
        e eVar2 = this.f66751o;
        if (eVar2 == null) {
            o.o("binding");
            throw null;
        }
        if (eVar2.f262579j == null) {
            eVar2.f262579j = (TextView) eVar2.f262570a.findViewById(R.id.sg6);
        }
        oj.o0(eVar2.f262579j.getPaint(), 0.8f);
        e eVar3 = this.f66751o;
        if (eVar3 == null) {
            o.o("binding");
            throw null;
        }
        if (eVar3.f262579j == null) {
            eVar3.f262579j = (TextView) eVar3.f262570a.findViewById(R.id.sg6);
        }
        eVar3.f262579j.setText(this.f66750n.f203051g);
        if (i16 == 0) {
            e eVar4 = this.f66751o;
            if (eVar4 == null) {
                o.o("binding");
                throw null;
            }
            TextView textViewA = eVar4.a();
            Context context = getContext();
            textViewA.setText(context != null ? context.getString(R.string.n3u, Integer.valueOf(this.f66750n.f203053i.f203023d)) : null);
            return;
        }
        e eVar5 = this.f66751o;
        if (eVar5 == null) {
            o.o("binding");
            throw null;
        }
        TextView textViewA2 = eVar5.a();
        Context context2 = getContext();
        o.d(context2);
        textViewA2.setTextColor(context2.getResources().getColor(R.color.FG_2));
        if (i16 == 1) {
            e eVar6 = this.f66751o;
            if (eVar6 == null) {
                o.o("binding");
                throw null;
            }
            TextView textViewA3 = eVar6.a();
            Context context3 = getContext();
            textViewA3.setText(context3 != null ? context3.getString(R.string.n4z) : null);
            return;
        }
        if (i16 == 2) {
            e eVar7 = this.f66751o;
            if (eVar7 == null) {
                o.o("binding");
                throw null;
            }
            TextView textViewA4 = eVar7.a();
            Context context4 = getContext();
            textViewA4.setText(context4 != null ? context4.getString(R.string.n4x) : null);
            return;
        }
        if (i16 != 3) {
            return;
        }
        e eVar8 = this.f66751o;
        if (eVar8 == null) {
            o.o("binding");
            throw null;
        }
        TextView textViewA5 = eVar8.a();
        Context context5 = getContext();
        textViewA5.setText(context5 != null ? context5.getString(R.string.n4y) : null);
    }

    public final void Y() {
        e eVar = this.f66751o;
        if (eVar == null) {
            o.o("binding");
            throw null;
        }
        if (eVar.f262571b == null) {
            eVar.f262571b = (RoundedCornerFrameLayout) eVar.f262570a.findViewById(R.id.sgc);
        }
        eVar.f262571b.setVisibility(8);
        e eVar2 = this.f66751o;
        if (eVar2 == null) {
            o.o("binding");
            throw null;
        }
        if (eVar2.f262574e == null) {
            eVar2.f262574e = (TextView) eVar2.f262570a.findViewById(R.id.f40135as2);
        }
        eVar2.f262574e.setVisibility(8);
    }

    public final void Z() {
        String biz = this.f66750n.f203049e;
        o.f(biz, "biz");
        if (!(biz.length() == 0)) {
            b bVar = this.f66750n;
            if (bVar.f203054m) {
                int i16 = bVar.f203055n;
                if (i16 != 0) {
                    X(i16);
                    e eVar = this.f66751o;
                    if (eVar == null) {
                        o.o("binding");
                        throw null;
                    }
                    if (eVar.f262577h == null) {
                        eVar.f262577h = (LinearLayout) eVar.f262570a.findViewById(R.id.sfi);
                    }
                    eVar.f262577h.setOnClickListener(new eu0.a(this));
                    e eVar2 = this.f66751o;
                    if (eVar2 == null) {
                        o.o("binding");
                        throw null;
                    }
                    if (eVar2.f262584o == null) {
                        eVar2.f262584o = (LinearLayout) eVar2.f262570a.findViewById(R.id.tn6);
                    }
                    eVar2.f262584o.setVisibility(8);
                    return;
                }
                X(i16);
                e eVar3 = this.f66751o;
                if (eVar3 == null) {
                    o.o("binding");
                    throw null;
                }
                if (eVar3.f262573d == null) {
                    eVar3.f262573d = (RelativeLayout) eVar3.f262570a.findViewById(R.id.f43397tz0);
                }
                eVar3.f262573d.setVisibility(8);
                e eVar4 = this.f66751o;
                if (eVar4 == null) {
                    o.o("binding");
                    throw null;
                }
                if (eVar4.f262577h == null) {
                    eVar4.f262577h = (LinearLayout) eVar4.f262570a.findViewById(R.id.sfi);
                }
                eVar4.f262577h.setOnClickListener(new eu0.b(this));
                com.tencent.wechat.iam.biz.o.f203015b.d(new g(this));
                return;
            }
        }
        Y();
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.dyo;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        f0 f0Var;
        super.onResume();
        b bVar = v0.f17960d;
        if (bVar != null) {
            if (!o.b(bVar, this.f66750n)) {
                this.f66750n = bVar;
                Z();
            }
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.BizProfileCardFragment", "acctResp is null, initEmptyView", null);
            Y();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        this.f66751o = new e(view);
        Z();
    }
}
