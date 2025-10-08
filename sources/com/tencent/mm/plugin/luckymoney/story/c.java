package com.tencent.mm.plugin.luckymoney.story;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.a8;
import dz0.w6;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.i9;

/* loaded from: classes10.dex */
public class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137152d;

    public c(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137152d = envelopeAppBarLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137152d;
        if (envelopeAppBarLayout.G1) {
            Intent intent = new Intent();
            ((w6) ((f5) bv4.n0.c(f5.class))).Rb(10, 2, 32, intent);
            intent.putExtra("finder_username", envelopeAppBarLayout.f137102x1.f403898o);
            if (x8.K0(envelopeAppBarLayout.f137102x1.f403907x)) {
                m2.j("MicroMsg.EnvelopeAppBarLayout", "same_receive_link is null", null);
            } else {
                String string = Uri.parse(envelopeAppBarLayout.f137102x1.f403907x).buildUpon().appendQueryParameter("fromscene", "2").appendQueryParameter("type", "2").build().toString();
                intent.putExtra("key_same_receive_link", string);
                i13.h.f266216i = string;
                m2.j("MicroMsg.EnvelopeAppBarLayout", "same_receive_link is %s", string);
            }
            intent.putExtra("key_packet_id", envelopeAppBarLayout.f137102x1.f403900q);
            intent.putExtra("key_enter_from_story", true);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("redbag_scene", 1);
                jSONObject.put("coverid", envelopeAppBarLayout.f137102x1.f403900q);
            } catch (Throwable th6) {
                m2.e("MicroMsg.EnvelopeAppBarLayout", "jump finder error, ", th6);
            }
            intent.putExtra("key_extra_info", jSONObject.toString());
            intent.putExtra("key_enter_profile_type", 52);
            boolean zI = envelopeAppBarLayout.i();
            b32.a1 a1Var = b32.a1.f11528a;
            if (zI) {
                ((f5) bv4.n0.c(f5.class)).getClass();
                a1Var.t(envelopeAppBarLayout.U, intent);
                envelopeAppBarLayout.U.overridePendingTransition(R.anim.f34733ea, R.anim.f34729e6);
            } else if (envelopeAppBarLayout.V != null) {
                ((f5) bv4.n0.c(f5.class)).getClass();
                a1Var.t(envelopeAppBarLayout.V, intent);
                envelopeAppBarLayout.V.overridePendingTransition(R.anim.f34733ea, R.anim.f34729e6);
            }
            i13.i.a(7);
            i13.h.a(84, envelopeAppBarLayout.f137107z1);
            g1.f137184n++;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("red_cover_id", envelopeAppBarLayout.f137102x1.f403900q);
                jSONObject2.put("finderusername", envelopeAppBarLayout.f137102x1.f403898o);
                jSONObject2.put("red_cover_type", 1);
            } catch (Throwable th7) {
                m2.e("MicroMsg.EnvelopeAppBarLayout", "jump finder error, ", th7);
            }
            ((a8) ((i9) bv4.n0.c(i9.class))).Ia("red_cover_link_unfold", 1, jSONObject2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
