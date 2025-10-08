package j43;

import android.content.Intent;
import android.view.View;
import dz0.w6;
import java.util.ArrayList;
import pp2.f5;
import pp2.w9;
import pp2.y9;
import wq4.o15;

/* loaded from: classes4.dex */
public class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final pp2.i f276651d;

    public b0(pp2.i iVar, v vVar) {
        this.f276651d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/masssend/ui/MassSendHistoryAdapter$OnClickFinderFeedListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        pp2.i iVar = this.f276651d;
        if (iVar != null) {
            Intent intent = new Intent();
            if ((iVar.f329481b.getInteger(25) & 4) > 0) {
                intent.putExtra("member_username", iVar.f329481b.getString(1));
            }
            intent.putExtra("feed_object_id", ah0.v.Y(iVar.f329481b.getString(0)));
            intent.putExtra("feed_object_nonceId", iVar.f329481b.getString(8));
            intent.putExtra("business_type", 0);
            intent.putExtra("finder_user_name", iVar.f329481b.getString(1));
            intent.putExtra("key_ec_source", iVar.f329481b.getString(24));
            if (iVar.f329481b.getByteString(26) != null) {
                intent.putExtra("key_share_byp_data", iVar.f329481b.getByteString(26).f181696a);
            }
            intent.putExtra("tab_type", 6);
            boolean zQe = ((w6) ((f5) bv4.n0.c(f5.class))).Qe();
            b32.a1 a1Var = b32.a1.f11528a;
            if (zQe) {
                ((w6) ((f5) bv4.n0.c(f5.class))).Rb(26, 2, 162, intent);
                ((f5) bv4.n0.c(f5.class)).getClass();
                a1Var.q(view.getContext(), intent);
            } else {
                intent.putExtra("KEY_AUTHORIZATION_CONTENT", rn0.q.t(((f12.m2) ((w9) bv4.n0.c(w9.class))).c(iVar.f329481b), null, null));
                intent.putExtra("KEY_FINDER_FORWARD_SOURCE", iVar.f329481b.getString(22));
                intent.putExtra("key_finder_teen_mode_scene", 1);
                intent.putExtra("key_finder_teen_mode_check", ((w6) ((f5) bv4.n0.c(f5.class))).Te());
                intent.putExtra("key_finder_teen_mode_user_name", iVar.g());
                intent.putExtra("key_finder_teen_mode_user_id", iVar.f329481b.getString(1));
                intent.putExtra("KEY_INTENT_ENTER_ITEM_ID", ah0.v.Y(iVar.f329481b.getString(0)));
                ((z22.u) ((a32.e) bv4.n0.c(a32.e.class))).Na(intent, view, 280L);
                y9 y9Var = (y9) bv4.n0.c(y9.class);
                new o15().set(0, Long.valueOf(ah0.v.Y(iVar.f329481b.getString(0))));
                wi2.o oVar = (wi2.o) y9Var;
                if (oVar.aa() && oVar.da()) {
                    ((w6) ((f5) bv4.n0.c(f5.class))).Rb(2, 2, 20, intent);
                    intent.putExtra("KEY_FINDER_JUMP_HOT_TAB", true);
                    intent.putExtra("KEY_OBJECT_ID", ah0.v.Y(iVar.f329481b.getString(0)));
                    intent.putExtra("KEY_OBJECT_NONCE_ID", iVar.f329481b.getString(8));
                    intent.putExtra("FROM_SCENE_KEY", 6);
                    ((f5) bv4.n0.c(f5.class)).getClass();
                    a1Var.y(view.getContext(), intent);
                } else {
                    ((w6) ((f5) bv4.n0.c(f5.class))).Rb(2, 2, 25, intent);
                    ((f5) bv4.n0.c(f5.class)).getClass();
                    a1Var.w(view.getContext(), intent, false);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/masssend/ui/MassSendHistoryAdapter$OnClickFinderFeedListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
