package b53;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ScanTranslationEvent;
import com.tencent.mm.plugin.scanner.p0;
import com.tencent.mm.plugin.scanner.y;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.media.base.image.BaseTranslationDataComponent;
import com.tencent.mm.ui.nk;
import com.tencent.mm.vfs.w6;
import dl.bt;
import gl.s9;
import hl.c1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import l43.k;
import l43.p;
import l43.r;
import nt0.w1;
import rg0.j1;
import tw4.e1;

/* loaded from: classes3.dex */
public class g extends l43.e implements b {

    /* renamed from: o, reason: collision with root package name */
    public final p f12676o;

    /* renamed from: p, reason: collision with root package name */
    public c1 f12677p;

    /* renamed from: q, reason: collision with root package name */
    public ValueAnimator f12678q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(p apiCenter) {
        super(apiCenter, null, 2, 0 == true ? 1 : 0);
        o.g(apiCenter, "apiCenter");
        this.f12676o = apiCenter;
    }

    @Override // l43.e, l43.n
    public p C() {
        return this.f12676o;
    }

    @Override // l43.e
    public View E(Context context) {
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e_9, (ViewGroup) null);
        this.f12677p = new c1(viewInflate);
        o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewInflate;
    }

    public final void M() {
        ValueAnimator valueAnimator = this.f12678q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        View viewG = G();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewG, arrayList.toArray(), "com/tencent/mm/plugin/media/menu/translate/LangTranslateLayer", "stopAndHide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewG.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewG, "com/tencent/mm/plugin/media/menu/translate/LangTranslateLayer", "stopAndHide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void N() {
        k kVar;
        i iVarD;
        a aVar;
        Object[] objArr;
        r rVar = this.f295706m;
        if (rVar == null || (kVar = rVar.f295711a) == null || (iVarD = kVar.d()) == null || (aVar = (a) D(a.class)) == null) {
            return;
        }
        f fVar = new f(this);
        BaseTranslationDataComponent baseTranslationDataComponent = (BaseTranslationDataComponent) aVar;
        baseTranslationDataComponent.f195986e = (int) (w1.s().hashCode() + System.currentTimeMillis());
        String str = iVarD.f12679a;
        baseTranslationDataComponent.f195987f = str;
        baseTranslationDataComponent.f195985d = fVar;
        if ((j1.d().o() == 6 || j1.d().o() == 4) ? false : true) {
            m2.e("MediaGallery.DefaultTranslateDataComponent", "network is not active", null);
            h hVar = baseTranslationDataComponent.f195985d;
            if (hVar != null) {
                g gVar = ((f) hVar).f12675a;
                gVar.M();
                e1.r(gVar.F(), gVar.F().getString(R.string.f46471wu), "");
                return;
            }
            return;
        }
        h hVar2 = baseTranslationDataComponent.f195985d;
        if (hVar2 != null) {
            g gVar2 = ((f) hVar2).f12675a;
            View viewG = gVar2.G();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewG, arrayList.toArray(), "com/tencent/mm/plugin/media/menu/translate/LangTranslateLayer", "onTranslationStartInternal", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewG.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewG, "com/tencent/mm/plugin/media/menu/translate/LangTranslateLayer", "onTranslationStartInternal", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            c1 c1Var = gVar2.f12677p;
            if (c1Var == null) {
                o.o("rootVB");
                throw null;
            }
            if (c1Var.f262529c == null) {
                c1Var.f262529c = (ImageView) c1Var.f262527a.findViewById(R.id.ma_);
            }
            ImageView imageView = c1Var.f262529c;
            o.f(imageView, "getScanTranslateLine(...)");
            int iK = is4.a.k(gVar2.F());
            ValueAnimator valueAnimator = gVar2.f12678q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(5000L);
            valueAnimatorOfFloat.addListener(new d(imageView));
            valueAnimatorOfFloat.addUpdateListener(new e(imageView, iK));
            valueAnimatorOfFloat.setRepeatMode(1);
            valueAnimatorOfFloat.setRepeatCount(-1);
            valueAnimatorOfFloat.start();
            gVar2.f12678q = valueAnimatorOfFloat;
            objArr = null;
        } else {
            objArr = null;
        }
        m2.j("MediaGallery.DefaultTranslateDataComponent", "start scan impl", objArr);
        s9 s9VarIa = ((p0) ((y) n0.c(y.class))).Ia(str);
        String strC = k2.c(baseTranslationDataComponent.getActivity());
        o.f(strC, "getActualTranslateLanguageIso(...)");
        if (s9VarIa == null || !TextUtils.equals(s9VarIa.field_toLang, strC) || !w6.k(s9VarIa.field_resultFile)) {
            m2.j("MediaGallery.DefaultTranslateDataComponent", "try to translate img %s, sessionId %d", str, Integer.valueOf(baseTranslationDataComponent.f195986e));
            ScanTranslationEvent scanTranslationEvent = new ScanTranslationEvent();
            bt btVar = scanTranslationEvent.f52084g;
            btVar.f212438a = 2;
            btVar.f212440c = str;
            btVar.f212439b = baseTranslationDataComponent.f195986e;
            baseTranslationDataComponent.f195987f = str;
            scanTranslationEvent.e();
            return;
        }
        m2.j("MediaGallery.DefaultTranslateDataComponent", "result already exist: raw: " + str + " translated: " + s9VarIa.field_resultFile + ", sessionId " + baseTranslationDataComponent.f195986e, null);
        Map map = baseTranslationDataComponent.f195988g;
        String field_resultFile = s9VarIa.field_resultFile;
        o.f(field_resultFile, "field_resultFile");
        ((HashMap) map).put(str, field_resultFile);
        h hVar3 = baseTranslationDataComponent.f195985d;
        if (hVar3 != null) {
            String field_resultFile2 = s9VarIa.field_resultFile;
            o.f(field_resultFile2, "field_resultFile");
            ((f) hVar3).a(field_resultFile2);
        }
    }

    @Override // l43.e, l43.l
    public void h() {
        this.f295707n = false;
    }

    @Override // l43.e, l43.l
    public void s(View parentView) throws Resources.NotFoundException, ClassNotFoundException {
        o.g(parentView, "parentView");
        super.s(parentView);
        c1 c1Var = this.f12677p;
        if (c1Var == null) {
            o.o("rootVB");
            throw null;
        }
        if (c1Var.f262530d == null) {
            c1Var.f262530d = (ImageView) c1Var.f262527a.findViewById(R.id.ma7);
        }
        c1Var.f262530d.setOnClickListener(new c(this));
        c1 c1Var2 = this.f12677p;
        if (c1Var2 == null) {
            o.o("rootVB");
            throw null;
        }
        if (c1Var2.f262528b == null) {
            c1Var2.f262528b = (FrameLayout) c1Var2.f262527a.findViewById(R.id.m_d);
        }
        FrameLayout frameLayout = c1Var2.f262528b;
        o.f(frameLayout, "getScanContainer(...)");
        Context context = frameLayout.getContext();
        int iE = nk.e(context);
        int iF = is4.a.f(context, R.dimen.f36550dv);
        is4.a.f(context, R.dimen.f36506cn);
        is4.a.f(context, R.dimen.f36506cn);
        is4.a.f(context, R.dimen.f36490c9);
        is4.a.f(context, R.dimen.f36511cs);
        int i16 = (iF * 2) + iE;
        int i17 = nk.i(context, 0);
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        }
        marginLayoutParams.leftMargin = 0;
        marginLayoutParams.rightMargin = 0;
        marginLayoutParams.topMargin = i17;
        marginLayoutParams.bottomMargin = i16;
        frameLayout.setLayoutParams(marginLayoutParams);
    }
}
