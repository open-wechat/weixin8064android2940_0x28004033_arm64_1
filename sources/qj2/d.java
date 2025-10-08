package qj2;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import b32.a1;
import b32.s1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.s;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.ad;
import dz0.w6;
import e64.j0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.o;
import oe2.o1;
import oe2.p1;
import oe2.w;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.m9;
import rg0.j1;
import rn0.q;
import s44.d1;
import s44.o0;
import wq4.mj;
import wq4.q04;

/* loaded from: classes9.dex */
public class d extends o0 {

    /* renamed from: c */
    public final String f337605c;

    /* renamed from: d */
    public FinderObject f337606d;

    /* renamed from: e */
    public long f337607e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, String TAG) {
        super(str);
        o.g(TAG, "TAG");
        this.f337605c = TAG;
        this.f337607e = -1L;
    }

    @Override // s44.o0
    public d1 a() {
        FinderObject finderObject = this.f337606d;
        if (finderObject == null) {
            return null;
        }
        FinderContact contact = finderObject.getContact();
        s1 s1VarH = contact != null ? b32.d.h(contact, null, false, 3, null) : null;
        return r7.f97042a.j(s1VarH != null ? s1VarH.G0() : null, s1VarH != null ? s1VarH.getAvatarUrl() : null, finderObject.getId(), finderObject, null);
    }

    @Override // s44.o0
    public boolean b(Context context) {
        String string;
        FinderContact contact;
        mj mjVarB;
        FinderContact contact2;
        FinderContact contact3;
        o.g(context, "context");
        if (this.f337606d != null) {
            Intent intent = new Intent();
            FinderObject finderObject = this.f337606d;
            String username = null;
            boolean zB = o.b((finderObject == null || (contact3 = finderObject.getContact()) == null) ? null : contact3.getUsername(), np2.c.e(context));
            FinderObject finderObject2 = this.f337606d;
            if (finderObject2 != null && (contact2 = finderObject2.getContact()) != null) {
                username = contact2.getUsername();
            }
            intent.putExtra("finder_username", username);
            FinderObject finderObject3 = this.f337606d;
            if (finderObject3 == null || (contact = finderObject3.getContact()) == null || (mjVarB = b32.d.b(contact, false)) == null || (string = mjVarB.getString(0)) == null) {
                string = "";
            }
            intent.putExtra("key_biz_username", string);
            a1 a1Var = a1.f11528a;
            if (zB) {
                ((f5) n0.c(f5.class)).getClass();
                a1Var.u(context, intent, 20, 2);
            } else {
                ((w6) ((f5) n0.c(f5.class))).Rb(20, 2, 32, intent);
                ((f5) n0.c(f5.class)).getClass();
                a1Var.t(context, intent);
            }
        }
        return this.f337606d != null;
    }

    @Override // s44.o0
    public boolean d(Context context, Bundle bundle) throws JSONException {
        m2.j(this.f337605c, "[doJump]", null);
        FinderObject finderObject = new FinderObject();
        j0 j0Var = this.f351847b;
        if (j0Var == null || !o.b(j0Var.f219189d, "5")) {
            return false;
        }
        finderObject.parseFrom(Base64.decode(j0Var.f219191f, 0));
        Intent intent = new Intent();
        intent.putExtra("feed_object_id", finderObject.getId());
        intent.putExtra("feed_object_nonceId", finderObject.getObjectNonceId());
        intent.putExtra("key_need_related_list", false);
        r7 r7Var = r7.f97042a;
        intent.putExtra("KEY_AUTHORIZATION_CONTENT", q.t(r7Var.i(r7.k(r7Var, FinderItem.Companion.a(finderObject, 0), false, null, 4, null)), null, null));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("feedId", v.t(finderObject.getId()));
        FinderContact contact = finderObject.getContact();
        jSONObject.put("finderusername", contact != null ? contact.getUsername() : null);
        intent.putExtra("key_extra_info", jSONObject.toString());
        ((w6) ((f5) n0.c(f5.class))).Rb(20, 2, 25, intent);
        ((f5) n0.c(f5.class)).getClass();
        a1 a1Var = a1.f11528a;
        o.d(context);
        m9.c(a1Var, context, intent, false, 4, null);
        return true;
    }

    @Override // s44.o0
    public CharSequence f() {
        FinderObject finderObject;
        FinderContact contact;
        return (!l() || (finderObject = this.f337606d) == null || (contact = finderObject.getContact()) == null) ? "" : b32.d.h(contact, null, false, 3, null).G0();
    }

    @Override // s44.o0
    public String h() {
        FinderObject finderObject = this.f337606d;
        String strQ0 = x8.q0(finderObject != null ? finderObject.getId() : 0L);
        o.f(strQ0, "getUnsignedLongString(...)");
        return strQ0;
    }

    @Override // s44.o0
    public CharSequence i() {
        FinderObjectDesc objectDesc;
        if (!l()) {
            return "";
        }
        FinderObject finderObject = this.f337606d;
        String description = (finderObject == null || (objectDesc = finderObject.getObjectDesc()) == null) ? null : objectDesc.getDescription();
        return description == null ? "" : description;
    }

    @Override // s44.o0
    public boolean j() {
        return true;
    }

    @Override // s44.o0
    public boolean k() {
        return false;
    }

    @Override // s44.o0
    public boolean l() {
        HashMap map = s.f124963o;
        FinderObject finderObject = this.f337606d;
        Boolean bool = (Boolean) s.f124963o.get(Long.valueOf(finderObject != null ? finderObject.getId() : 0L));
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }

    @Override // s44.o0
    public void m(String str, j0 j0Var) {
        Objects.toString(j0Var);
        super.m(str, j0Var);
        if (j0Var == null || x8.K0(j0Var.f219191f)) {
            return;
        }
        byte[] bArrDecode = Base64.decode(j0Var.f219191f, 0);
        FinderObject finderObject = new FinderObject();
        this.f337606d = finderObject;
        finderObject.parseFrom(bArrDecode);
    }

    @Override // s44.o0
    public void n() {
    }

    @Override // s44.o0
    public boolean o(FrameLayout container) {
        o.g(container, "container");
        container.removeAllViews();
        if (!l()) {
            return false;
        }
        ImageView imageView = (ImageView) container.findViewWithTag(this.f337605c);
        if (imageView == null) {
            imageView = new ImageView(container.getContext());
        }
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        container.addView(imageView);
        r(imageView);
        return true;
    }

    @Override // s44.o0
    public boolean p(FrameLayout container) {
        o.g(container, "container");
        container.toString();
        ImageView imageView = (ImageView) container.findViewWithTag(this.f337605c);
        if (imageView == null) {
            imageView = new ImageView(container.getContext());
        }
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        container.removeAllViews();
        container.addView(imageView);
        r(imageView);
        return true;
    }

    @Override // s44.o0
    public boolean q(FrameLayout container) {
        f0 f0Var;
        o.g(container, "container");
        container.toString();
        boolean zL = l();
        boolean z16 = false;
        String str = this.f337605c;
        if (zL) {
            FinderObject finderObject = this.f337606d;
            if (finderObject == null) {
                f0Var = null;
            } else {
                if (finderObject.getId() == this.f337607e) {
                    return true;
                }
                this.f337607e = finderObject.getId();
                ImageView imageView = (ImageView) container.findViewWithTag(str);
                if (imageView == null) {
                    imageView = new ImageView(container.getContext());
                    imageView.setTag(str);
                    container.removeAllViews();
                    container.addView(imageView);
                }
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                FinderItem finderItemA = FinderItem.Companion.a(finderObject, finderObject.getObjectType());
                FinderObjectDesc objectDesc = finderObject.getObjectDesc();
                if (objectDesc != null && objectDesc.getMediaType() == 2) {
                    z16 = true;
                }
                f40 f40Var = z16 ? f40.f119621e : f40.f119622f;
                if (x8.L0(finderItemA.getMediaList())) {
                    m2.s(str, "setCustomThumbView: mediaList:" + finderItemA.getMediaList(), null);
                } else {
                    p1 p1Var = p1.f319052a;
                    fj0.d dVarE = p1Var.e();
                    q04 first = finderItemA.getMediaList().getFirst();
                    o.f(first, "getFirst(...)");
                    gj0.c cVarB = dVarE.b(new oe2.d1(first, f40Var, null, 4, null), p1Var.h(o1.f319025d));
                    c cVar = new c(imageView);
                    cVarB.getClass();
                    cVarB.f247285d = cVar;
                    cVarB.a();
                }
                f0Var = f0.f319900a;
            }
            if (f0Var == null) {
                m2.s(str, "setCustomThumbView: finderObject is null", null);
            }
        } else {
            View viewFindViewWithTag = container.findViewWithTag("Finder.TextStatusProvider.invalidView");
            if (viewFindViewWithTag == null) {
                viewFindViewWithTag = ad.b(container.getContext()).inflate(R.layout.b_5, (ViewGroup) container, false);
                o.f(viewFindViewWithTag, "inflate(...)");
                viewFindViewWithTag.setTag("Finder.TextStatusProvider.invalidView");
                container.removeAllViews();
                container.addView(viewFindViewWithTag);
            }
            Object objM = j1.u().d().m(y2.USERINFO_FINDER_TEXT_STATUS_FEED_INVALID_WORDING_STRING, "");
            o.e(objM, "null cannot be cast to non-null type kotlin.String");
            String str2 = (String) objM;
            if (!(str2.length() == 0)) {
                m2.j(str, "[checkShowValidLayout] wording=".concat(str2), null);
                TextView textView = (TextView) viewFindViewWithTag.findViewById(R.id.hei);
                if (textView != null) {
                    textView.setText(str2);
                }
            }
            View viewFindViewById = viewFindViewWithTag.findViewById(R.id.heg);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/provider/FinderStatusCustomParts", "setCustomThumbView", "(Landroid/widget/FrameLayout;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/provider/FinderStatusCustomParts", "setCustomThumbView", "(Landroid/widget/FrameLayout;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById2 = viewFindViewWithTag.findViewById(R.id.heh);
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/provider/FinderStatusCustomParts", "setCustomThumbView", "(Landroid/widget/FrameLayout;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/provider/FinderStatusCustomParts", "setCustomThumbView", "(Landroid/widget/FrameLayout;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById3 = viewFindViewWithTag.findViewById(R.id.h0d);
            if (viewFindViewById3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/provider/FinderStatusCustomParts", "setCustomThumbView", "(Landroid/widget/FrameLayout;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/provider/FinderStatusCustomParts", "setCustomThumbView", "(Landroid/widget/FrameLayout;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return true;
    }

    public final void r(ImageView imageView) {
        FinderContact contact;
        FinderObject finderObject = this.f337606d;
        String avatarUrl = (finderObject == null || (contact = finderObject.getContact()) == null) ? null : b32.d.h(contact, null, false, 3, null).getAvatarUrl();
        p1 p1Var = p1.f319052a;
        p1Var.a().c(new w(avatarUrl, null, 2, null), imageView, p1Var.h(o1.f319029h));
    }
}
