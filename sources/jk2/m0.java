package jk2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import jm2.g1;
import jm2.m1;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.q2;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import org.json.JSONObject;
import org.libpag.PAGFile;
import org.libpag.PAGView;
import ph5.c1;
import ph5.q0;
import pp2.o5;
import pp2.s5;
import pp2.u5;
import pp2.v5;
import pp2.w5;
import wq4.md2;
import wq4.nd2;
import wq4.pd2;
import wq4.qd2;
import wq4.rd2;
import wq4.sd2;
import wq4.xd2;
import wq4.xp3;
import wq4.zd2;

@cv4.b
/* loaded from: classes2.dex */
public final class m0 extends bv4.w implements w5 {

    /* renamed from: g */
    public static final Pattern f280589g = Pattern.compile("<_wc_custom_link_.+? (.*?)>(.*?)</_wc_custom_link_>");

    /* renamed from: h */
    public static final Pattern f280590h = Pattern.compile("<_wc_custom_img_.+? (.*?)/>");

    /* renamed from: d */
    public final Map f280591d = c1.j(new oh5.l("FinderObjectDynamicImageKey_FinderAdPoiIcon", Integer.valueOf(R.raw.icons_filled_location)), new oh5.l("icons_outlined_like_1.5pt.svg", Integer.valueOf(R.raw.icons_outlined_like)), new oh5.l("finder_thank_fireworks_icon.png", Integer.valueOf(R.drawable.cr1)), new oh5.l("arrow_right_regular.svg", Integer.valueOf(R.raw.arrow_regular_right)), new oh5.l("icons_outlined_red_envelope.svg", Integer.valueOf(R.raw.icons_outlined_red_envelope)), new oh5.l("icons_filled_red_envelope.svg", Integer.valueOf(R.raw.icons_filled_red_envelope_big)), new oh5.l("finder_thank_party_icon.png", Integer.valueOf(R.drawable.cwy)), new oh5.l("camera_regular.svg", Integer.valueOf(R.raw.camera_regular)), new oh5.l("heart_medium.svg", Integer.valueOf(R.raw.heart_medium)));

    /* renamed from: e */
    public String f280592e = "";

    /* renamed from: f */
    public q2 f280593f;

    public static final void Ba(LinearLayout linearLayout, kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.c0 c0Var2, ViewGroup viewGroup) {
        if (c0Var.f292771d && c0Var2.f292771d) {
            linearLayout.animate().alpha(0.0f).setDuration(400L).setListener(new e0(viewGroup, linearLayout));
        }
    }

    public static Map Sa(m0 m0Var, CharSequence richText, int i16, int i17, int i18, Object obj) {
        Map mapC;
        if ((i18 & 2) != 0) {
            i16 = -1;
        }
        if ((i18 & 4) != 0) {
            i17 = -1;
        }
        m0Var.getClass();
        kotlin.jvm.internal.o.g(richText, "richText");
        if (i16 == -1) {
            i16 = wk5.n0.H(richText, '<', 0, false, 6, null);
        }
        if (i17 == -1) {
            i17 = wk5.n0.H(richText, '>', 0, false, 6, null);
        }
        q0 q0Var = q0.f327432d;
        return (i16 < 0 || i17 < 0 || i17 <= i16 || (mapC = da.c(richText.subSequence(i16, i17 + 1).toString(), "_wc_custom_img_", null)) == null) ? q0Var : mapC;
    }

    public static boolean cb(m0 m0Var, TextView view, String str, String str2, boolean z16, int i16, int i17, Object obj) {
        ao2.i iVar;
        Object next;
        int i18 = (i17 & 16) != 0 ? 0 : i16;
        m0Var.getClass();
        if (str2 == null || str2.length() == 0) {
            return false;
        }
        String strR = wk5.i0.r(str2, "$$", str, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strR);
        Map mapSa = Sa(m0Var, strR, 0, 0, 6, null);
        Resources resources = a3.f181964e;
        kotlin.jvm.internal.o.f(resources, "getResources(...)");
        o5 o5VarPa = m0Var.Pa(mapSa, resources);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new e(o5VarPa.f329527a, wk5.n0.I(strR, "<", 0, false, 6, null), wk5.n0.I(strR, ">", 0, false, 6, null)));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            if (eVar.f280550b >= 0 && eVar.f280551c >= 0) {
                kotlin.jvm.internal.o.g(view, "view");
                dl2.c0.f214813a.getClass();
                Iterator it5 = dl2.c0.f214815c.iterator();
                while (true) {
                    iVar = null;
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it5.next();
                    if (kotlin.jvm.internal.o.b(((nd2) next).getString(3), eVar.f280549a)) {
                        break;
                    }
                }
                nd2 nd2Var = (nd2) next;
                if (nd2Var != null) {
                    String string = z16 ? nd2Var.getString(1) : nd2Var.getString(2);
                    if (!(string == null || string.length() == 0)) {
                        iVar = new ao2.i(string, R.id.ou1, view);
                    }
                }
                if (iVar != null) {
                    iVar.f8268g = o1.f319025d;
                    int textSize = i18 == 0 ? (int) view.getTextSize() : i18;
                    iVar.setBounds(0, 0, textSize, textSize);
                    iVar.f8267f = 204;
                    spannableStringBuilder.setSpan(new y45.n(iVar, 1), eVar.f280550b, eVar.f280551c + 1, 17);
                }
            }
            return false;
        }
        view.setVisibility(0);
        view.setText(spannableStringBuilder);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Ca(ViewGroup viewGroup, v5 v5Var, di5.p pVar) {
        FrameLayout.LayoutParams layoutParams;
        Context context = viewGroup.getContext();
        String str = v5Var.f329610k;
        boolean z16 = !(str == null || wk5.n0.K(str));
        WeImageView weImageView = new WeImageView(context);
        int dimension = (int) viewGroup.getContext().getResources().getDimension(R.dimen.dh);
        int i16 = z16 ? -1 : dimension;
        if (viewGroup instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i16, i16);
            layoutParams2.addRule(13);
            layoutParams = layoutParams2;
        } else {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i16, i16);
            layoutParams3.gravity = 17;
            layoutParams = layoutParams3;
        }
        weImageView.setVisibility(4);
        if (!z16) {
            weImageView.setLayoutParams(layoutParams);
            viewGroup.addView(weImageView);
            weImageView.post(new m(pVar, weImageView));
            return;
        }
        weImageView.setLayoutParams(new LinearLayout.LayoutParams(dimension, dimension));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setGravity(17);
        linearLayout.addView(weImageView);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setPadding(0, context.getResources().getDimensionPixelOffset(R.dimen.d9), 0, 0);
        textView.setVisibility(4);
        textView.setShadowLayer(20.0f, 0.0f, 8.0f, context.getResources().getColor(R.color.UN_BW_0_Alpha_0_3));
        textView.setText(v5Var.f329610k);
        textView.setTextSize(0, is4.a.f(context, R.dimen.co));
        textView.setTextColor(context.getResources().getColor(R.color.an));
        linearLayout.addView(textView);
        viewGroup.addView(linearLayout);
        linearLayout.post(new n(pVar, textView, weImageView));
    }

    public final y45.m Fa(Map map, Resources resources, boolean z16, int i16, di5.a aVar) throws Resources.NotFoundException {
        boolean z17;
        String string;
        y45.m mVar;
        o5 o5VarPa = Pa(map, resources);
        int i17 = z16 ? o5VarPa.f329529c : o5VarPa.f329528b;
        Size size = o5VarPa.f329530d;
        int width = size.getWidth() == 0 ? i16 : size.getWidth();
        int height = size.getHeight() == 0 ? i16 : size.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/res/FinderDynamicIconResService", "getIconSpan", "(Ljava/util/Map;Landroid/content/res/Resources;ZILkotlin/jvm/functions/Function0;)Lcom/tencent/mm/ui/widget/FixAlphaImageSpan;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/res/FinderDynamicIconResService", "getIconSpan", "(Ljava/util/Map;Landroid/content/res/Resources;ZILkotlin/jvm/functions/Function0;)Lcom/tencent/mm/ui/widget/FixAlphaImageSpan;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        dl2.c0 c0Var = dl2.c0.f214813a;
        String str = o5VarPa.f329527a;
        nd2 nd2VarA = c0Var.a(str);
        boolean z18 = wk5.i0.w(str, "http://", false) || wk5.i0.w(str, "https://", false);
        if (nd2VarA == null) {
            z17 = true;
            string = z18 ? str : null;
        } else if (z16) {
            string = nd2VarA.getString(2);
            z17 = true;
        } else {
            z17 = true;
            string = nd2VarA.getString(1);
        }
        boolean z19 = o5VarPa.f329532f;
        boolean z26 = o5VarPa.f329531e;
        boolean z27 = (!z18 || (!z16 && z26) || (z16 && z19)) ? z17 : false;
        m2.j("Finder.DynamicIconResService", "[getIconSpan] needDye:" + z27 + " isRemoteURL:" + z18 + " isDark:" + z16 + " hasLightColor:" + z26 + " hasDarkColor:" + z19, null);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmapCreateBitmap);
        if (z27) {
            Ka(bitmapDrawable, i17);
            bitmapDrawable.setBounds(0, 0, width, height);
            mVar = new y45.m(bitmapDrawable, 2);
            mVar.f429879e = str;
        } else {
            bitmapDrawable.setBounds(0, 0, width, height);
            mVar = new y45.m(bitmapDrawable, 2);
        }
        y45.m mVar2 = mVar;
        if (string != null) {
            m2.j("Finder.DynamicIconResService", "[getIconSpan] url=".concat(string), null);
            p1 p1Var = p1.f319052a;
            gj0.c cVarB = p1Var.e().b(new z3(string, f40.f119621e), p1Var.h(o1.f319025d));
            w wVar = new w(bitmapDrawable, z18, i17, this, aVar);
            cVarB.getClass();
            cVarB.f247285d = wVar;
            cVarB.a();
            return mVar2;
        }
        m2.j("Finder.DynamicIconResService", "[getIconSpan] no server data, use local res, dynamicImage=".concat(str), null);
        Integer num = (Integer) this.f280591d.get(str);
        if (num == null) {
            return mVar2;
        }
        Drawable drawableE = gk.e(a3.f181960a, num.intValue(), i17);
        drawableE.setBounds(0, 0, width, height);
        y45.m mVar3 = new y45.m(drawableE, 2);
        mVar3.f429879e = str;
        return mVar3;
    }

    public final ForegroundColorSpan Ia(Map map, Resources resources, int i16) {
        Object objM311constructorimpl;
        String str = (String) map.get("._wc_custom_link_.$color");
        if (str != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(Integer.valueOf(Na(str)));
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            if (Result.m317isFailureimpl(objM311constructorimpl)) {
                objM311constructorimpl = null;
            }
            Integer num = (Integer) objM311constructorimpl;
            if (num != null) {
                i16 = num.intValue();
            }
        }
        return new ForegroundColorSpan(i16);
    }

    public final Drawable Ka(Drawable drawable, int i16) {
        kotlin.jvm.internal.o.g(drawable, "drawable");
        if (i16 == 0) {
            drawable.mutate().setColorFilter(null);
            return drawable;
        }
        int iArgb = Color.argb(255, Color.red(i16), Color.green(i16), Color.blue(i16));
        int iAlpha = Color.alpha(i16);
        drawable.mutate().setColorFilter(new PorterDuffColorFilter(iArgb, PorterDuff.Mode.SRC_ATOP));
        drawable.setAlpha(iAlpha);
        return drawable;
    }

    public final void Ma(String str, boolean z16, di5.p pVar) {
        nd2 nd2VarA = dl2.c0.f214813a.a(str);
        boolean z17 = true;
        String string = nd2VarA != null ? z16 ? nd2VarA.getString(1) : nd2VarA.getString(2) : null;
        if (string != null && string.length() != 0) {
            z17 = false;
        }
        if (z17) {
            ah0.v.V(new z(pVar));
            return;
        }
        p1 p1Var = p1.f319052a;
        gj0.c cVarB = p1Var.e().b(new z3(string, f40.f119621e), p1Var.h(o1.f319025d));
        y yVar = new y(pVar, string);
        cVarB.getClass();
        cVarB.f247285d = yVar;
        cVarB.a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:1022:0x0a8d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int Na(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 3296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jk2.m0.Na(java.lang.String):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public pp2.o5 Pa(java.util.Map r12, android.content.res.Resources r13) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jk2.m0.Pa(java.util.Map, android.content.res.Resources):pp2.o5");
    }

    public SpannableString Ra(CharSequence richText, int i16, boolean z16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(richText, "richText");
        m2.j("Finder.DynamicIconResService", "parseRichText: richText=" + ((Object) richText) + " textSize=" + i16, null);
        Resources resources = a3.f181960a.getResources();
        boolean z17 = oj.C() || z16;
        int iH = wk5.n0.H(richText, '<', 0, false, 6, null);
        int iH2 = wk5.n0.H(richText, '>', 0, false, 6, null);
        if (iH < 0 || iH2 < 0 || iH2 <= iH) {
            return new SpannableString(richText);
        }
        Map mapSa = Sa(this, richText, 0, 0, 6, null);
        if (mapSa.isEmpty()) {
            return new SpannableString(richText);
        }
        CharSequence charSequenceX = wk5.n0.X(richText, iH, iH2 + 1, "$$");
        kotlin.jvm.internal.o.d(resources);
        y45.m mVarFa = Fa(mapSa, resources, z17, i16, null);
        SpannableString spannableString = new SpannableString(charSequenceX);
        spannableString.setSpan(mVarFa, iH, iH + 2, 33);
        return spannableString;
    }

    public final void Ta(ViewGroup viewGroup, pd2 pd2Var, String str, v5 v5Var) {
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
        LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
        linearLayout.setTag("playLikeFloatPagView");
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(mb3.b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        d05.e.launch$default((d05.e) c1VarA, null, null, new d0(pd2Var, this, linearLayout, str, viewGroup, c0Var, c0Var2, v5Var, null), 3, null);
    }

    public void aa(ViewGroup itemView, View btnIv, View view, v5 iConfig, di5.l callback) {
        Object obj;
        rd2 rd2Var;
        qd2 qd2Var;
        String string;
        pd2 pd2VarC;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(btnIv, "btnIv");
        kotlin.jvm.internal.o.g(iConfig, "iConfig");
        kotlin.jvm.internal.o.g(callback, "callback");
        FinderObject finderObject = iConfig.f329607h;
        if (finderObject != null) {
            if (itemView.findViewWithTag("playLikeFloatPagView") == null) {
                vb(finderObject);
                zd2 object_extend = finderObject.getObject_extend();
                if (object_extend != null && (rd2Var = (rd2) object_extend.getCustom(27)) != null && (qd2Var = (qd2) rd2Var.getCustom(2)) != null && (string = qd2Var.getString(0)) != null) {
                    if (!(string.length() > 0)) {
                        string = null;
                    }
                    if (string != null && (pd2VarC = dl2.c0.f214813a.c(string)) != null) {
                        pn2.f0.m(pn2.f0.f329013a, btnIv, 0L, 2, null);
                        ArrayList arrayList = new ArrayList(pd2VarC.getList(3));
                        if (arrayList.size() > 1) {
                            arrayList.remove(this.f280592e);
                        }
                        String string2 = (String) arrayList.get(hi5.f.a(System.currentTimeMillis()).e(0, arrayList.size()));
                        kotlin.jvm.internal.o.d(string2);
                        this.f280592e = string2;
                        if (iConfig.f329611l.length() > 0) {
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append(string2);
                            sb6.append("\n" + iConfig.f329611l);
                            string2 = sb6.toString();
                        }
                        Ta(itemView, pd2VarC, string2, iConfig);
                    }
                }
            } else {
                m2.s("Finder.DynamicIconResService", "Animation is not finish!", null);
            }
            z = true;
        }
        if (z) {
            obj = null;
        } else {
            obj = null;
            Ca(itemView, iConfig, new u(iConfig, this, callback, btnIv, view));
        }
        callback.invoke(obj);
    }

    public void da(View btnIv, View view) {
        kotlin.jvm.internal.o.g(btnIv, "btnIv");
        pn2.f0.m(pn2.f0.f329013a, btnIv, 0L, 2, null);
        try {
            PAGView pAGView = view instanceof PAGView ? (PAGView) view : null;
            if (pAGView != null) {
                pAGView.setVisibility(0);
                pAGView.setProgress(0.0d);
                pAGView.setRepeatCount(1);
                pAGView.setComposition(PAGFile.Load(btnIv.getContext().getAssets(), "finder_like_animate.pag"));
                pAGView.play();
            }
        } catch (Throwable th6) {
            m2.e("Finder.DynamicIconResService", "playIconInTimeLineFeedLikeAnimDefault e:" + th6, null);
        }
    }

    public void fa(WeImageView iv5, TextView tv5, s5 iConfig) {
        String string;
        boolean z16;
        kotlin.jvm.internal.o.g(iv5, "iv");
        kotlin.jvm.internal.o.g(tv5, "tv");
        kotlin.jvm.internal.o.g(iConfig, "iConfig");
        iv5.setVisibility(8);
        int dimension = iv5.getLayoutParams().width > 0 ? iv5.getLayoutParams().width : (int) iv5.getResources().getDimension(R.dimen.cz);
        String str = "";
        if (iConfig.f329581c) {
            String str2 = iConfig.f329580b;
            if (str2 == null || str2.length() == 0) {
                z16 = false;
            } else {
                SpannableString spannableStringL2 = w5.L2(this, wk5.i0.r(str2, "$$", "", false), dimension, false, 4, null);
                tv5.setVisibility(0);
                tv5.setText(spannableStringL2);
                tv5.postInvalidate();
                z16 = true;
            }
            if (z16) {
                return;
            }
        }
        tv5.setVisibility(8);
        iv5.setVisibility(0);
        boolean z17 = iConfig.f329579a;
        p1 p1Var = p1.f319052a;
        if (z17) {
            if (iConfig.f329583e) {
                iv5.setImageResource(R.raw.icon_outlined_support);
                iv5.setIconColor(a3.f181964e.getColor(R.color.FG_0));
                return;
            }
            nd2 nd2VarA = dl2.c0.f214813a.a("FinderObjectDynamicImageKey_FinderFavOffIcon");
            if (oj.C() ? !(nd2VarA == null || (string = nd2VarA.getString(1)) == null) : !(nd2VarA == null || (string = nd2VarA.getString(2)) == null)) {
                str = string;
            }
            if (str.length() == 0) {
                iv5.setImageDrawable(gk.e(iv5.getContext(), R.raw.icons_outlined_star_new, iv5.getContext().getResources().getColor(R.color.FG_0)));
                iv5.setIconColor(is4.a.d(iv5.getContext(), R.color.FG_0));
                return;
            }
            gj0.c cVarB = p1Var.e().b(new z3(str, f40.f119621e), p1Var.h(o1.f319025d));
            i iVar = new i(iv5, this);
            cVarB.getClass();
            cVarB.f247285d = iVar;
            cVarB.f();
            return;
        }
        xd2 xd2Var = iConfig.f329582d;
        if (xd2Var != null) {
            String string2 = null;
            String string3 = xd2Var != null ? xd2Var.getString(10) : null;
            if (string3 != null && string3.length() != 0) {
                z = false;
            }
            if (!z) {
                if (oj.C()) {
                    xd2 xd2Var2 = iConfig.f329582d;
                    if (xd2Var2 != null) {
                        string2 = xd2Var2.getString(9);
                    }
                } else {
                    xd2 xd2Var3 = iConfig.f329582d;
                    if (xd2Var3 != null) {
                        string2 = xd2Var3.getString(10);
                    }
                }
                gj0.c cVarB2 = p1Var.e().b(new z3(string2, f40.f119621e), p1Var.h(o1.f319025d));
                k kVar = new k(iv5, this);
                cVarB2.getClass();
                cVarB2.f247285d = kVar;
                cVarB2.f();
                return;
            }
        }
        iv5.setImageDrawable(gk.e(iv5.getContext(), R.raw.icon_outlined_awesome, iv5.getContext().getResources().getColor(R.color.FG_0)));
        iv5.setIconColor(is4.a.d(iv5.getContext(), R.color.FG_0));
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0084 A[PHI: r2
  0x0084: PHI (r2v14 java.lang.String) = (r2v7 java.lang.String), (r2v13 java.lang.String), (r2v20 java.lang.String) binds: [B:80:0x0081, B:71:0x0061, B:60:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ga(com.tencent.mm.ui.widget.imageview.WeImageView r6, pp2.v5 r7) {
        /*
            r5 = this;
            java.lang.String r0 = "iv"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r0 = "iConfig"
            kotlin.jvm.internal.o.g(r7, r0)
            r0 = 0
            r6.setLayerPaint(r0)
            r0 = 0
            r6.setIconColor(r0)
            com.tencent.mm.protocal.protobuf.FinderObject r1 = r7.f329607h
            if (r1 != 0) goto L18
            goto L98
        L18:
            boolean r2 = r7.f329602c
            r3 = 1
            r4 = 27
            if (r2 == 0) goto L40
            r5.vb(r1)
            wq4.zd2 r2 = r1.getObject_extend()
            if (r2 == 0) goto L98
            com.tencent.mm.protobuf.f r2 = r2.getCustom(r4)
            wq4.rd2 r2 = (wq4.rd2) r2
            if (r2 == 0) goto L98
            com.tencent.mm.protobuf.f r2 = r2.getCustom(r0)
            wq4.md2 r2 = (wq4.md2) r2
            if (r2 == 0) goto L98
            r4 = 3
            java.lang.String r2 = r2.getString(r4)
            if (r2 != 0) goto L84
            goto L98
        L40:
            boolean r2 = r7.f329601b
            if (r2 == 0) goto L64
            r5.vb(r1)
            wq4.zd2 r2 = r1.getObject_extend()
            if (r2 == 0) goto L98
            com.tencent.mm.protobuf.f r2 = r2.getCustom(r4)
            wq4.rd2 r2 = (wq4.rd2) r2
            if (r2 == 0) goto L98
            com.tencent.mm.protobuf.f r2 = r2.getCustom(r0)
            wq4.md2 r2 = (wq4.md2) r2
            if (r2 == 0) goto L98
            java.lang.String r2 = r2.getString(r0)
            if (r2 != 0) goto L84
            goto L98
        L64:
            r5.vb(r1)
            wq4.zd2 r2 = r1.getObject_extend()
            if (r2 == 0) goto L98
            com.tencent.mm.protobuf.f r2 = r2.getCustom(r4)
            wq4.rd2 r2 = (wq4.rd2) r2
            if (r2 == 0) goto L98
            com.tencent.mm.protobuf.f r2 = r2.getCustom(r0)
            wq4.md2 r2 = (wq4.md2) r2
            if (r2 == 0) goto L98
            java.lang.String r2 = r2.getString(r3)
            if (r2 != 0) goto L84
            goto L98
        L84:
            boolean r4 = r7.f329603d
            if (r4 == 0) goto L8e
            boolean r4 = com.tencent.mm.ui.oj.C()
            if (r4 == 0) goto L8f
        L8e:
            r0 = r3
        L8f:
            jk2.j0 r4 = new jk2.j0
            r4.<init>(r1, r7, r6, r5)
            r5.Ma(r2, r0, r4)
            r0 = r3
        L98:
            if (r0 != 0) goto L9d
            r5.lb(r6, r7)
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jk2.m0.ga(com.tencent.mm.ui.widget.imageview.WeImageView, pp2.v5):void");
    }

    public final void hb(ImageView imageView, u5 u5Var) {
        xd2 xd2Var = u5Var.f329594c;
        imageView.setVisibility(u5Var.f329593b > 0 ? 0 : 8);
        if (xd2Var != null) {
            String string = xd2Var.getString(18);
            if (!(string == null || string.length() == 0)) {
                p1 p1Var = p1.f319052a;
                p1Var.e().c(new z3(xd2Var.getString(18), f40.f119621e), imageView, p1Var.h(o1.f319025d));
                imageView.setColorFilter(is4.a.d(imageView.getContext(), R.color.an), PorterDuff.Mode.SRC_ATOP);
                return;
            }
        }
        imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_filled_little_like, imageView.getContext().getResources().getColor(R.color.an)));
        imageView.setEnabled(false);
    }

    public final void lb(WeImageView weImageView, v5 v5Var) throws Resources.NotFoundException, IOException {
        Drawable drawableE;
        FinderObject finderObject = v5Var.f329607h;
        String string = null;
        m2.j("Finder.DynamicIconResService", "[setIconInTimeLineFeedLikeDefault] ".concat(ah0.v.t(finderObject != null ? finderObject.getId() : 0L)), null);
        weImageView.setAlpha(1.0f);
        boolean zC = oj.C();
        boolean z16 = v5Var.f329601b;
        int i16 = R.raw.finder_outlined_like_private;
        boolean z17 = true;
        if (z16) {
            weImageView.setTag(1);
            Resources resources = weImageView.getContext().getResources();
            if (!v5Var.f329602c) {
                i16 = R.raw.finder_full_like;
            }
            drawableE = fv4.a.e(resources, i16, 0.0f);
        } else {
            weImageView.setTag(0);
            Resources resources2 = weImageView.getContext().getResources();
            if (!v5Var.f329602c) {
                i16 = R.raw.finder_full_like_outlined;
            }
            drawableE = fv4.a.e(resources2, i16, 0.0f);
        }
        xd2 xd2Var = v5Var.f329606g;
        p1 p1Var = p1.f319052a;
        int i17 = R.color.BW_0_Alpha_0_9;
        if (xd2Var == null || v5Var.f329604e || v5Var.f329605f || v5Var.f329602c) {
            weImageView.setLayerPaint(null);
            weImageView.setIconColor(0);
            xd2 xd2Var2 = v5Var.f329606g;
            String string2 = xd2Var2 != null ? xd2Var2.getString(14) : null;
            if (string2 != null && string2.length() != 0) {
                z17 = false;
            }
            if (z17 || v5Var.f329602c || v5Var.f329604e) {
                if (!v5Var.f329601b || v5Var.f329602c) {
                    Resources resources3 = weImageView.getContext().getResources();
                    if (!v5Var.f329603d) {
                        i17 = R.color.u6;
                    }
                    weImageView.setIconColor(resources3.getColor(i17));
                } else {
                    weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.Red_100));
                }
                weImageView.setImageDrawable(drawableE);
            } else {
                ij0.i iVarH = p1Var.h(o1.f319042x);
                iVarH.f270491g = R.drawable.c44;
                fj0.d dVarE = p1Var.e();
                if (!v5Var.f329603d || zC) {
                    xd2 xd2Var3 = v5Var.f329606g;
                    if (xd2Var3 != null) {
                        string = xd2Var3.getString(14);
                    }
                } else {
                    xd2 xd2Var4 = v5Var.f329606g;
                    if (xd2Var4 != null) {
                        string = xd2Var4.getString(13);
                    }
                }
                dVarE.b(new z3(string, f40.f119621e), iVarH).c(weImageView);
            }
        } else {
            String string3 = v5Var.f329601b ? (!v5Var.f329603d || zC) ? xd2Var.getString(7) : xd2Var.getString(8) : (!v5Var.f329603d || zC) ? xd2Var.getString(14) : xd2Var.getString(13);
            weImageView.setLayerPaint(null);
            weImageView.setIconColor(0);
            if (string3 != null && string3.length() != 0) {
                z17 = false;
            }
            if (z17) {
                if (v5Var.f329601b) {
                    weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.Red_100));
                } else {
                    Resources resources4 = weImageView.getContext().getResources();
                    if (!v5Var.f329603d) {
                        i17 = R.color.u6;
                    }
                    weImageView.setIconColor(resources4.getColor(i17));
                }
                weImageView.setImageDrawable(drawableE);
            } else {
                ij0.i iVarH2 = p1Var.h(o1.f319042x);
                iVarH2.f270491g = R.drawable.c44;
                p1Var.e().b(new z3(string3, f40.f119621e), iVarH2).c(weImageView);
            }
        }
        if (v5Var.f329600a || !v5Var.f329609j) {
            weImageView.setIconColor(is4.a.d(weImageView.getContext(), v5Var.f329603d ? R.color.BW_0_Alpha_0_4 : R.color.mr));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0086 A[PHI: r0
  0x0086: PHI (r0v9 java.lang.String) = (r0v8 java.lang.String), (r0v18 java.lang.String), (r0v24 java.lang.String) binds: [B:138:0x0083, B:129:0x0062, B:120:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0193  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ma(android.widget.TextView r24, pp2.p5 r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 737
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jk2.m0.ma(android.widget.TextView, pp2.p5):void");
    }

    public void ob(ImageView iv5, v5 iConfig, Drawable defaultIcon) {
        zd2 object_extend;
        rd2 rd2Var;
        md2 md2Var;
        kotlin.jvm.internal.o.g(iv5, "iv");
        kotlin.jvm.internal.o.g(iConfig, "iConfig");
        kotlin.jvm.internal.o.g(defaultIcon, "defaultIcon");
        FinderObject finderObject = iConfig.f329607h;
        String string = (finderObject == null || (object_extend = finderObject.getObject_extend()) == null || (rd2Var = (rd2) object_extend.getCustom(27)) == null || (md2Var = (md2) rd2Var.getCustom(0)) == null) ? null : md2Var.getString(2);
        if (string == null || string.length() == 0) {
            iv5.setImageDrawable(defaultIcon);
        } else {
            kotlin.jvm.internal.o.d(string);
            Ma(string, true, new k0(iv5, defaultIcon));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x005f A[PHI: r0
  0x005f: PHI (r0v9 java.lang.String) = (r0v8 java.lang.String), (r0v20 java.lang.String) binds: [B:87:0x005c, B:78:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void sa(android.widget.TextView r27, pp2.q5 r28) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jk2.m0.sa(android.widget.TextView, pp2.q5):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void sb(com.tencent.mm.ui.widget.imageview.WeImageView r5, pp2.r5 r6) {
        /*
            r4 = this;
            boolean r0 = r6.f329570c
            if (r0 == 0) goto Lb
            r6 = 2131690822(0x7f0f0546, float:1.9010698E38)
            r5.setImageResource(r6)
            goto L4a
        Lb:
            wq4.xd2 r6 = r6.f329569b
            if (r6 == 0) goto L44
            r0 = 10
            java.lang.String r1 = r6.getString(r0)
            if (r1 == 0) goto L20
            int r1 = r1.length()
            if (r1 != 0) goto L1e
            goto L20
        L1e:
            r1 = 0
            goto L21
        L20:
            r1 = 1
        L21:
            if (r1 == 0) goto L24
            goto L44
        L24:
            oe2.p1 r1 = oe2.p1.f319052a
            fj0.d r2 = r1.e()
            oe2.z3 r3 = new oe2.z3
            java.lang.String r6 = r6.getString(r0)
            com.tencent.mm.plugin.finder.storage.f40 r0 = com.tencent.mm.plugin.finder.storage.f40.f119621e
            r3.<init>(r6, r0)
            java.lang.String r6 = "null cannot be cast to non-null type android.widget.ImageView"
            kotlin.jvm.internal.o.e(r5, r6)
            oe2.o1 r6 = oe2.o1.C
            ij0.i r6 = r1.h(r6)
            r2.c(r3, r5, r6)
            goto L4a
        L44:
            r6 = 2131690759(0x7f0f0507, float:1.901057E38)
            r5.setImageResource(r6)
        L4a:
            r6 = 0
            r5.setLayerPaint(r6)
            android.content.Context r6 = r5.getContext()
            android.content.res.Resources r6 = r6.getResources()
            r0 = 2131100293(0x7f060285, float:1.7812963E38)
            int r6 = r6.getColor(r0)
            r5.setIconColor(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jk2.m0.sb(com.tencent.mm.ui.widget.imageview.WeImageView, pp2.r5):void");
    }

    public final FinderObject vb(FinderObject finderObject) {
        xp3 xp3Var;
        xp3 xp3Var2;
        xp3 xp3Var3;
        rd2 rd2Var;
        qd2 qd2Var;
        JSONObject json;
        rd2 rd2Var2;
        sd2 sd2Var;
        JSONObject json2;
        rd2 rd2Var3;
        md2 md2Var;
        JSONObject json3;
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119011eb).getValue()).p()).intValue() == 1) {
            finderObject.setObject_extend(null);
        }
        String strT = ah0.v.t(finderObject.getId());
        StringBuilder sb6 = new StringBuilder("feedId=");
        sb6.append(strT);
        sb6.append(" icon=");
        zd2 object_extend = finderObject.getObject_extend();
        sb6.append((object_extend == null || (rd2Var3 = (rd2) object_extend.getCustom(27)) == null || (md2Var = (md2) rd2Var3.getCustom(0)) == null || (json3 = md2Var.toJSON()) == null) ? null : n0.a(json3));
        sb6.append("\nwording=");
        zd2 object_extend2 = finderObject.getObject_extend();
        sb6.append((object_extend2 == null || (rd2Var2 = (rd2) object_extend2.getCustom(27)) == null || (sd2Var = (sd2) rd2Var2.getCustom(1)) == null || (json2 = sd2Var.toJSON()) == null) ? null : n0.a(json2));
        sb6.append("\npag=");
        zd2 object_extend3 = finderObject.getObject_extend();
        sb6.append((object_extend3 == null || (rd2Var = (rd2) object_extend3.getCustom(27)) == null || (qd2Var = (qd2) rd2Var.getCustom(2)) == null || (json = qd2Var.toJSON()) == null) ? null : n0.a(json));
        sb6.append("\ncarouselWording=");
        zd2 object_extend4 = finderObject.getObject_extend();
        sb6.append((object_extend4 == null || (xp3Var3 = (xp3) object_extend4.getCustom(41)) == null) ? null : xp3Var3.getString(4));
        sb6.append("\ntoastWording=");
        zd2 object_extend5 = finderObject.getObject_extend();
        sb6.append((object_extend5 == null || (xp3Var2 = (xp3) object_extend5.getCustom(41)) == null) ? null : xp3Var2.getString(0));
        sb6.append("\neducationWording=");
        zd2 object_extend6 = finderObject.getObject_extend();
        sb6.append((object_extend6 == null || (xp3Var = (xp3) object_extend6.getCustom(41)) == null) ? null : xp3Var.getString(2));
        sb6.append('\n');
        m2.j("Finder.DynamicIconResService", sb6.toString(), null);
        return finderObject;
    }

    public void ya(TextView tv5, ViewGroup viewGroup, v5 iConfig) {
        rd2 rd2Var;
        sd2 sd2Var;
        xp3 xp3Var;
        kotlin.jvm.internal.o.g(tv5, "tv");
        kotlin.jvm.internal.o.g(iConfig, "iConfig");
        FinderObject finderObject = iConfig.f329607h;
        if (finderObject == null) {
            return;
        }
        g1 g1Var = m1.f281150g;
        m1 m1Var = m1.f281151h;
        int iL = m1Var.l(finderObject);
        boolean zBooleanValue = ((Boolean) m1Var.k(finderObject).f319907d).booleanValue();
        if (viewGroup != null) {
            viewGroup.setTag(R.id.e5w, Boolean.valueOf(zBooleanValue));
        }
        m2.j("Finder.DynamicIconResService", "_setTextInTimeLineFeedLike feedId:" + ah0.v.t(finderObject.getId()) + " likeCount=" + iL, null);
        if (iConfig.f329602c) {
            sj.c(tv5);
            String strI = w2.i(m1Var.l(finderObject));
            if (viewGroup != null) {
                viewGroup.setTag(R.id.e61, strI);
            }
            tv5.setText(strI);
        } else if (iL > 0) {
            String strG = w2.g(2, iL);
            sj.a(tv5);
            if (viewGroup != null) {
                viewGroup.setTag(R.id.e61, strG);
            }
            tv5.setText(strG);
        } else {
            vb(finderObject);
            zd2 object_extend = finderObject.getObject_extend();
            String string = (object_extend == null || (xp3Var = (xp3) object_extend.getCustom(41)) == null) ? null : xp3Var.getString(4);
            zd2 object_extend2 = finderObject.getObject_extend();
            boolean z16 = true;
            String string2 = (object_extend2 == null || (rd2Var = (rd2) object_extend2.getCustom(27)) == null || (sd2Var = (sd2) rd2Var.getCustom(1)) == null) ? null : sd2Var.getString(4);
            if (string == null || string.length() == 0) {
                if (string2 == null || string2.length() == 0) {
                    xd2 xd2Var = iConfig.f329606g;
                    String string3 = xd2Var != null ? xd2Var.getString(11) : null;
                    if (string3 != null && string3.length() != 0) {
                        z16 = false;
                    }
                    if (z16) {
                        string = tv5.getContext().getString(R.string.d1d);
                        kotlin.jvm.internal.o.d(string);
                    } else {
                        xd2 xd2Var2 = iConfig.f329606g;
                        if (xd2Var2 == null || (string = xd2Var2.getString(11)) == null) {
                            string = "";
                        }
                    }
                } else {
                    string = string2;
                }
            }
            sj.c(tv5);
            tv5.setText(string);
            if (viewGroup != null) {
                viewGroup.setTag(R.id.e61, "0");
            }
        }
        if (!iConfig.f329609j) {
            tv5.setTextColor(tv5.getContext().getResources().getColor(iConfig.f329603d ? R.color.BW_0_Alpha_0_4 : R.color.mr));
        } else if (iConfig.f329603d) {
            tv5.setTextColor(tv5.getContext().getResources().getColor(R.color.BW_0_Alpha_0_9));
        } else {
            tv5.setTextColor(tv5.getContext().getResources().getColor(R.color.u6));
        }
    }
}
