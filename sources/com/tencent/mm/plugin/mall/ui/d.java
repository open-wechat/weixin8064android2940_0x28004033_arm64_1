package com.tencent.mm.plugin.mall.ui;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.api.WeAppOpenDeclarePromptBundle;
import com.tencent.mm.plugin.appbrand.service.c5;
import com.tencent.mm.plugin.wallet_core.model.mall.MallFunction;
import com.tencent.mm.plugin.wallet_core.model.mall.MallNews;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f139571d;

    /* renamed from: e */
    public final /* synthetic */ MallFunction f139572e;

    /* renamed from: f */
    public final /* synthetic */ i f139573f;

    public d(i iVar, int i16, MallFunction mallFunction) {
        this.f139573f = iVar;
        this.f139571d = i16;
        this.f139572e = mallFunction;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mall/ui/FunctionListAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h hVar = this.f139573f.f139618f;
        if (hVar != null) {
            y yVar = (y) hVar;
            yVar.getClass();
            int i16 = this.f139571d;
            MallFunction mallFunction = this.f139572e;
            if (mallFunction != null) {
                boolean z16 = false;
                boolean z17 = (sf4.c.a(mallFunction.f169789d) || x8.K0(mallFunction.f169799q)) ? false : true;
                MallIndexBaseUI mallIndexBaseUI = yVar.f139738a;
                if (z17) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "onFunctionItemClick show disclaimer funcId=%s", mallFunction.f169789d);
                    String string = mallIndexBaseUI.getString(R.string.gsz);
                    String string2 = mallIndexBaseUI.getString(R.string.vi);
                    WeAppOpenDeclarePromptBundle weAppOpenDeclarePromptBundle = new WeAppOpenDeclarePromptBundle();
                    weAppOpenDeclarePromptBundle.f70640d = 2;
                    weAppOpenDeclarePromptBundle.f70642f = string;
                    weAppOpenDeclarePromptBundle.f70643g = mallFunction.f169799q;
                    weAppOpenDeclarePromptBundle.f70644h = string2;
                    weAppOpenDeclarePromptBundle.f70645i = false;
                    weAppOpenDeclarePromptBundle.f70641e = mallFunction.f169789d;
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("weapp_open_declare_prompt_key", weAppOpenDeclarePromptBundle);
                    if (!(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_appbrand_dialog_optimize_switch, 1) == 1)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "handleFunctionByAppBrand clicfg_appbrand_dialog_optimize_switch close", null);
                    } else if (!x8.K0(mallFunction.f169794i)) {
                        if (((h91.n) ((c5) bv4.n0.c(c5.class))).aa(mallFunction.f169794i, bundle)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "handleFunctionByAppBrand, intercept by AppBrandNativeLink, nativeUrl = %s", mallFunction.f169794i);
                            sf4.f.b().f(mallFunction.f169789d);
                            sf4.g.b().d(mallFunction.f169789d);
                            if (mallFunction.f169797o != null) {
                                sf4.f.b().d(mallFunction);
                            }
                            if (i16 >= 0) {
                                MallNews mallNews = mallFunction.f169797o;
                                String str = (mallNews == null || x8.K0(mallNews.f169804g)) ? "" : mallFunction.f169797o.f169804g;
                                ArrayList arrayList2 = mallIndexBaseUI.f139474m;
                                int size = arrayList2 == null ? 0 : arrayList2.size();
                                boolean zD = i.d(mallFunction);
                                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                                Object[] objArr = new Object[10];
                                objArr[0] = mallFunction.f169789d;
                                objArr[1] = Integer.valueOf(size);
                                objArr[2] = 0;
                                objArr[3] = Integer.valueOf(i16);
                                objArr[4] = str;
                                objArr[5] = Integer.valueOf(zD ? 2 : 1);
                                objArr[6] = 1;
                                objArr[7] = 0;
                                objArr[8] = 0;
                                objArr[9] = 0;
                                g0Var.c(10881, objArr);
                            }
                            z16 = true;
                        }
                    }
                    if (!z16) {
                        AppCompatActivity context = mallIndexBaseUI.getContext();
                        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
                        aVar.f198315a = string;
                        aVar.f198335s = mallFunction.f169799q;
                        aVar.f198338v = string2;
                        aVar.E = new w(yVar, mallFunction, i16);
                        aVar.A = true;
                        aVar.G = new x(yVar, mallFunction);
                        com.tencent.mm.ui.widget.dialog.g0 g0Var2 = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
                        g0Var2.e(aVar);
                        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
                        if (a0Var != null) {
                            a0Var.a(g0Var2.f198412r);
                        }
                        g0Var2.show();
                    }
                } else {
                    mallIndexBaseUI.P6(mallFunction, i16);
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14419, mallIndexBaseUI.f139473i, 4, Integer.valueOf(mallFunction.f169798p));
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MallIndexBaseUI", "onFunctionItemClick functionItem null; pos=%d", Integer.valueOf(i16));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mall/ui/FunctionListAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
