package dk1;

import android.content.Context;
import android.os.SystemClock;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.brandservice.ui.BrandServiceIndexUI;
import com.tencent.mm.plugin.brandservice.ui.base.BrandServiceSortView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wechat.mm.brand_service.u;
import com.tencent.wechat.mm.brand_service.v;
import java.util.HashMap;
import java.util.HashSet;
import rt.z;
import vw4.l;
import vw4.n;
import wq4.im;
import x90.x;

/* loaded from: classes7.dex */
public class e implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrandServiceSortView f212080a;

    public e(BrandServiceSortView brandServiceSortView) {
        this.f212080a = brandServiceSortView;
    }

    @Override // vw4.l
    public View a(n nVar, View view, ViewGroup viewGroup, int i16, int i17, boolean z16, boolean z17) {
        j jVar;
        View viewInflate;
        boolean z18 = x8.f182599a;
        SystemClock.elapsedRealtime();
        BrandServiceSortView brandServiceSortView = this.f212080a;
        Context context = brandServiceSortView.getContext();
        if (view == null) {
            viewInflate = LayoutInflater.from(context).inflate(R.layout.f44349o2, (ViewGroup) null);
            jVar = new j();
            jVar.f212086c = (TextView) viewInflate.findViewById(R.id.bdd);
            jVar.f212085b = viewInflate.findViewById(R.id.cgr);
            jVar.f212088e = (ImageView) viewInflate.findViewById(R.id.f39819w4);
            jVar.f212087d = (ImageView) viewInflate.findViewById(R.id.k9j);
            jVar.f212089f = (TextView) viewInflate.findViewById(R.id.awx);
            jVar.f212090g = viewInflate.findViewById(R.id.mkr);
            viewInflate.setTag(jVar);
        } else {
            jVar = (j) view.getTag();
            viewInflate = view;
        }
        im imVar = (im) nVar.f387048b;
        if (imVar == null) {
            m2.e("MicroMsg.BrandServiceSortView", "should not be empty", null);
            return viewInflate;
        }
        if (brandServiceSortView.f186282p && z16) {
            jVar.f212086c.setText(nVar.f387047a);
            jVar.f212086c.setVisibility(0);
        } else {
            jVar.f212086c.setVisibility(8);
        }
        String str = imVar.f401714d;
        jVar.f212084a = str;
        jVar.f212088e.setTag(str);
        ((w) ((z) n0.c(z.class))).ga(jVar.f212088e, jVar.f212084a);
        String strL2 = imVar.f401715e.l2();
        TextView textView = jVar.f212089f;
        int textSize = (int) textView.getTextSize();
        int i18 = BrandServiceSortView.f88611J;
        brandServiceSortView.getClass();
        if (textView == null) {
            m2.s("MicroMsg.BrandServiceSortView", "display area is null", null);
        } else if (x8.K0(strL2)) {
            m2.s("MicroMsg.BrandServiceSortView", "remark is null", null);
        } else {
            HashMap map = brandServiceSortView.f88612s;
            SpannableString spannableString = (SpannableString) map.get(strL2);
            if (spannableString == null) {
                try {
                    SpannableString spannableString2 = new SpannableString(((w90.e) ((x) n0.c(x.class))).Ia(context, strL2, textSize));
                    map.put(strL2, spannableString2);
                    textView.setText(spannableString2);
                } catch (Exception unused) {
                    m2.s("MicroMsg.BrandServiceSortView", "error, set empty str", null);
                    textView.setText("");
                }
            } else {
                textView.setText(spannableString);
            }
        }
        int i19 = imVar.f401716f.field_status;
        ImageView imageView = jVar.f212087d;
        brandServiceSortView.getClass();
        imageView.setVisibility(8);
        if (brandServiceSortView.getMode() == 0 && z17) {
            jVar.f212090g.setBackgroundResource(R.drawable.f38115q6);
        } else {
            jVar.f212090g.setBackgroundResource(R.drawable.bfj);
        }
        if (brandServiceSortView.f186283q) {
            View view2 = jVar.f212085b;
            view2.setPadding(view2.getPaddingLeft(), jVar.f212085b.getPaddingTop(), (int) brandServiceSortView.getContext().getResources().getDimension(R.dimen.f36378d), jVar.f212085b.getPaddingBottom());
        } else {
            View view3 = jVar.f212085b;
            view3.setPadding(view3.getPaddingLeft(), jVar.f212085b.getPaddingTop(), (int) brandServiceSortView.getContext().getResources().getDimension(R.dimen.i_), jVar.f212085b.getPaddingBottom());
        }
        SystemClock.elapsedRealtime();
        h hVar = brandServiceSortView.C;
        if (hVar != null) {
            String str2 = imVar.f401714d;
            BrandServiceIndexUI brandServiceIndexUI = (BrandServiceIndexUI) hVar;
            if (brandServiceIndexUI.f88561g == 1) {
                HashSet hashSet = brandServiceIndexUI.f88566o;
                if (!hashSet.contains(Integer.valueOf(i16))) {
                    hashSet.add(Integer.valueOf(i16));
                    com.tencent.wechat.aff.brand_service.a aVar = com.tencent.wechat.aff.brand_service.a.f202667b;
                    com.tencent.wechat.mm.brand_service.w wVar = new com.tencent.wechat.mm.brand_service.w();
                    v vVar = new v();
                    vVar.f204037g = u.Expose;
                    boolean z19 = x8.f182599a;
                    vVar.f204036f = System.currentTimeMillis();
                    vVar.f204034d = aVar.b();
                    vVar.f204038h = "7_2";
                    vVar.f204039i = "me_bizlist";
                    vVar.f204040m = str2 != null ? str2 : "";
                    vVar.f204042o = String.valueOf(i16 + 1);
                    wVar.f204076d = vVar;
                    aVar.e(wVar);
                }
            }
        }
        return viewInflate;
    }
}
