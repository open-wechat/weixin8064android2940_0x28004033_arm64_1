package c04;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.g;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.ad;
import com.tencent.mm.view.CropImageView;
import fz3.d;
import java.lang.ref.WeakReference;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import nt0.b2;
import nt0.w6;
import nt0.x1;
import nt0.x7;
import p53.u0;
import r53.i3;
import rg0.j1;
import rj.k;
import rt.c0;
import rt.z;
import w90.e;
import wq4.q64;
import wq4.q84;
import wq4.r50;
import wq4.s84;
import wu0.f;
import x61.r;
import x90.x;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a */
    public static final c f18975a = new c();

    /* renamed from: b */
    public static final List f18976b = new ArrayList(Arrays.asList(Double.valueOf(0.75d), Double.valueOf(1.0d), Double.valueOf(1.3333333333333333d)));

    public final void a(ImageView imageView, d3 contact, String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("attachRound", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
        o.g(contact, "contact");
        if (z16 || !contact.u2()) {
            f fVar = new f();
            fVar.f417294o = R.drawable.bgo;
            fVar.f417282c = true;
            fVar.f417299t = true;
            vu0.a.b().h(str, imageView, fVar.a());
        } else {
            ((w) ((z) n0.c(z.class))).ga(imageView, contact.h1());
        }
        SnsMethodCalculate.markEndTimeMs("attachRound", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
    }

    public final View b(Context context) {
        SnsMethodCalculate.markStartTimeMs("buildSnsCardView", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
        o.g(context, "context");
        View viewInflate = ad.b(context).inflate(R.layout.dyn, (ViewGroup) null, false);
        o.f(viewInflate, "inflate(...)");
        SnsMethodCalculate.markEndTimeMs("buildSnsCardView", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
        return viewInflate;
    }

    public final String c(String url) throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("getCacheKey", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
        o.g(url, "url");
        byte[] bytes = url.getBytes(wk5.c.f393260a);
        o.f(bytes, "getBytes(...)");
        String strG = k.g(bytes);
        o.f(strG, "getMessageDigest(...)");
        SnsMethodCalculate.markEndTimeMs("getCacheKey", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
        return strG;
    }

    public final List d(TimeLineObject tlObject) {
        SnsMethodCalculate.markStartTimeMs("getShowMediaList", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
        o.g(tlObject, "tlObject");
        SnsMethodCalculate.markStartTimeMs("shouldShowImageStyle", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
        r50 r50Var = tlObject.ContentObj;
        q64 q64Var = r50Var.f408753n;
        boolean z16 = (q64Var != null && q64Var.f408056d == 8) && q64Var.f408067r > 0 && r50Var.f408750h.size() > 1;
        SnsMethodCalculate.markEndTimeMs("shouldShowImageStyle", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
        if (!z16) {
            List listA = dx3.f.a(tlObject);
            SnsMethodCalculate.markEndTimeMs("getShowMediaList", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
            return listA;
        }
        ArrayList arrayList = new ArrayList();
        if (d.f234378a.a()) {
            arrayList.add(dx3.f.a(tlObject).get(1));
        } else {
            arrayList.add(dx3.f.a(tlObject).get(0));
        }
        SnsMethodCalculate.markEndTimeMs("getShowMediaList", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
        return arrayList;
    }

    public final void e(View root, String url, float f16, float f17, String str, String str2, int i16) throws Resources.NotFoundException {
        Context context;
        ImageView imageView;
        TextView textView;
        c cVar;
        ImageView imageView2;
        double dDoubleValue;
        SnsMethodCalculate.markStartTimeMs("updateCardView", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
        o.g(root, "root");
        o.g(url, "url");
        ImageView imageView3 = (ImageView) root.findViewById(R.id.bcb);
        TextView textView2 = (TextView) root.findViewById(R.id.b9_);
        ImageView imageView4 = (ImageView) root.findViewById(R.id.sg8);
        TextView textView3 = (TextView) root.findViewById(R.id.sg9);
        TextView textView4 = (TextView) root.findViewById(R.id.ptk);
        View viewFindViewById = root.findViewById(R.id.sg_);
        View viewFindViewById2 = root.findViewById(R.id.sga);
        ImageView imageView5 = (ImageView) root.findViewById(R.id.sol);
        Context context2 = root.getContext();
        imageView3.setImageResource(R.color.d);
        o.d(context2);
        o.d(imageView5);
        SnsMethodCalculate.markStartTimeMs("updateThumbSize", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
        int iB = is4.a.b(context2, r.CTRL_INDEX);
        if (f16 <= 0.0f || f17 <= 0.0f) {
            context = context2;
            imageView = imageView4;
            textView = textView4;
            ViewGroup.LayoutParams layoutParams = imageView3.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iB;
                layoutParams.height = iB;
                imageView3.setLayoutParams(layoutParams);
            }
            ViewGroup.LayoutParams layoutParams2 = imageView5.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = iB;
                layoutParams2.height = iB;
                imageView5.setLayoutParams(layoutParams2);
            }
            SnsMethodCalculate.markEndTimeMs("updateThumbSize", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
        } else {
            textView = textView4;
            double d16 = iB;
            imageView = imageView4;
            SnsMethodCalculate.markStartTimeMs("findClosestRatio", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
            if (f16 <= 0.0f || f17 <= 0.0f) {
                context = context2;
                SnsMethodCalculate.markEndTimeMs("findClosestRatio", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
                dDoubleValue = 0.75d;
            } else {
                double d17 = f16 / f17;
                SnsMethodCalculate.markStartTimeMs("findClosestRatio", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
                ArrayList arrayList = (ArrayList) f18976b;
                context = context2;
                dDoubleValue = ((Number) arrayList.get(0)).doubleValue();
                double dAbs = Math.abs(d17 - dDoubleValue);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    double dDoubleValue2 = ((Number) it.next()).doubleValue();
                    double dAbs2 = Math.abs(d17 - dDoubleValue2);
                    if (dAbs2 < dAbs) {
                        dDoubleValue = dDoubleValue2;
                        dAbs = dAbs2;
                    }
                }
                SnsMethodCalculate.markEndTimeMs("findClosestRatio", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
                SnsMethodCalculate.markEndTimeMs("findClosestRatio", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
            }
            int i17 = (int) (d16 / dDoubleValue);
            ViewGroup.LayoutParams layoutParams3 = imageView3.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.width = iB;
                layoutParams3.height = i17;
                imageView3.setLayoutParams(layoutParams3);
            }
            ViewGroup.LayoutParams layoutParams4 = imageView5.getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.width = iB;
                layoutParams4.height = i17;
                imageView5.setLayoutParams(layoutParams4);
            }
            ViewGroup.LayoutParams layoutParams5 = imageView5.getLayoutParams();
            layoutParams5.width = iB;
            layoutParams5.height = i17;
            imageView5.setLayoutParams(layoutParams5);
            if (f16 / f17 < 0.33000001311302185d) {
                SnsMethodCalculate.markStartTimeMs("updateBizSharePicImageViewCropWithLongPic", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
                if (imageView3 instanceof CropImageView) {
                    m2.j("MicroMsg.BizPicMsgCardHelper", "updateBizSharePicImageViewCrop", null);
                    ((CropImageView) imageView3).setCropRect(new RectF(0.0f, 0.0f, 1.0f, 0.2f));
                }
                SnsMethodCalculate.markEndTimeMs("updateBizSharePicImageViewCropWithLongPic", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
            } else {
                SnsMethodCalculate.markStartTimeMs("resetBizSharePicImageViewCropWithLongPic", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
                if (imageView3 instanceof CropImageView) {
                    m2.j("MicroMsg.BizPicMsgCardHelper", "resetBizSharePicImageViewCropWithLongPic", null);
                    ((CropImageView) imageView3).setCropRect(new RectF(0.0f, 0.0f, 1.0f, 1.0f));
                }
                SnsMethodCalculate.markEndTimeMs("resetBizSharePicImageViewCropWithLongPic", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
            }
            SnsMethodCalculate.markEndTimeMs("updateThumbSize", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
        }
        o.d(textView2);
        o.d(viewFindViewById);
        o.d(viewFindViewById2);
        SnsMethodCalculate.markStartTimeMs("updateContentSize", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
        Context context3 = context;
        int iB2 = is4.a.b(context3, r.CTRL_INDEX);
        ViewGroup.LayoutParams layoutParams6 = textView2.getLayoutParams();
        layoutParams6.width = iB2;
        textView2.setLayoutParams(layoutParams6);
        ViewGroup.LayoutParams layoutParams7 = viewFindViewById.getLayoutParams();
        layoutParams7.width = iB2;
        viewFindViewById.setLayoutParams(layoutParams7);
        ViewGroup.LayoutParams layoutParams8 = viewFindViewById2.getLayoutParams();
        layoutParams8.width = iB2;
        viewFindViewById2.setLayoutParams(layoutParams8);
        SnsMethodCalculate.markEndTimeMs("updateContentSize", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
        String string = str2 != null ? wk5.n0.q0(str2).toString() : null;
        if (TextUtils.isEmpty(string)) {
            textView2.setVisibility(4);
        } else {
            textView2.setVisibility(0);
            ((e) ((x) n0.c(x.class))).getClass();
            textView2.setText(a0.i(context3, string));
        }
        String string2 = a3.f181960a.getResources().getString(R.string.o_8);
        o.f(string2, "getString(...)");
        String str3 = String.format(string2, Arrays.copyOf(new Object[]{String.valueOf(i16), string}, 2));
        o.f(str3, "format(...)");
        imageView3.setContentDescription(str3);
        if (TextUtils.isEmpty(url)) {
            cVar = this;
        } else {
            f fVar = new f();
            fVar.f417294o = R.color.ajf;
            fVar.f417280a = true;
            cVar = this;
            fVar.C = cVar.c(url);
            vu0.a.b().h(url, imageView3, fVar.a());
        }
        textView.setText(String.valueOf(i16));
        SnsMethodCalculate.markStartTimeMs("refreshSrcInfo", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
        if (str == null || imageView == null || textView3 == null) {
            m2.j("MicroMsg.BizPicMsgCardHelper", "param null", null);
            SnsMethodCalculate.markEndTimeMs("refreshSrcInfo", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
        } else {
            if (x8.K0(str)) {
                m2.j("MicroMsg.BizPicMsgCardHelper", "srcUsername null", null);
            }
            if (b2.E(str)) {
                imageView2 = imageView;
                ((w) ((z) n0.c(z.class))).ga(imageView2, str);
            } else {
                imageView2 = imageView;
                ((w) ((z) n0.c(z.class))).ga(imageView2, " ");
                imageView2.setImageResource(R.drawable.bgo);
            }
            x xVar = (x) n0.c(x.class);
            float textSize = textView3.getTextSize();
            ((e) xVar).getClass();
            textView3.setText(a0.j(context3, "", textSize));
            imageView2.setVisibility(0);
            textView3.setVisibility(0);
            ((o53.a) ((u0) n0.c(u0.class))).getClass();
            String strC = x1.c(str);
            if (x8.K0(strC)) {
                strC = str;
            }
            imageView2.setTag(str);
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
            if (!x8.K0(str) && (d3VarN == null || ((int) d3VarN.f61774x2) <= 0)) {
                imageView2.setTag(str);
                ((w6) x7.a()).a(str, "", new a(new WeakReference(imageView2), textView3, context3));
            } else if (b2.E(str)) {
                o.d(d3VarN);
                if (!d3VarN.u2()) {
                    ((w) ((c0) n0.c(c0.class))).getClass();
                    if (g.a(str) == null) {
                        ((w) ((rt.a0) n0.c(rt.a0.class))).getClass();
                        q0 q0VarQ0 = b1.ma().q0(str);
                        if (q0VarQ0 != null && !x8.K0(q0VarQ0.d())) {
                            cVar.a(imageView2, d3VarN, q0VarQ0.d(), true);
                        }
                    }
                }
                x xVar2 = (x) n0.c(x.class);
                float textSize2 = textView3.getTextSize();
                ((e) xVar2).getClass();
                textView3.setText(a0.j(context3, strC, textSize2));
            } else {
                x xVar3 = (x) n0.c(x.class);
                String string3 = context3.getResources().getString(R.string.o8y);
                float textSize3 = textView3.getTextSize();
                ((e) xVar3).getClass();
                textView3.setText(a0.j(context3, string3, textSize3));
            }
            SnsMethodCalculate.markEndTimeMs("refreshSrcInfo", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
        }
        SnsMethodCalculate.markEndTimeMs("updateCardView", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
    }

    public final void f(View root, q84 media, String str, String str2, int i16) {
        SnsMethodCalculate.markStartTimeMs("updateCardView", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
        o.g(root, "root");
        o.g(media, "media");
        s84 s84Var = media.f408109p;
        e(root, "", s84Var.f409681d, s84Var.f409682e, str, str2, i16);
        ImageView imageView = (ImageView) root.findViewById(R.id.bcb);
        imageView.setTag(media.f408099d);
        l4.Na().o(media, imageView, hashCode(), true, com.tencent.mm.storage.w6.d(), false, null, new b(media, imageView));
        SnsMethodCalculate.markEndTimeMs("updateCardView", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper");
    }
}
