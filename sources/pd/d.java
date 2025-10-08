package pd;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.LinearLayout;
import com.tencent.luggage.game.widget.input.WAGamePanelInputEditText;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ui.ma;
import com.tencent.mm.plugin.appbrand.widget.input.g1;
import com.tencent.mm.plugin.appbrand.widget.input.k2;
import com.tencent.mm.plugin.appbrand.widget.input.t3;
import com.tencent.mm.plugin.appbrand.widget.input.w4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ck;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import fe1.o;
import fe1.t;
import java.util.ArrayList;
import java.util.Collections;
import s35.m;

/* loaded from: classes12.dex */
public class d extends t3 {
    public static c G;
    public static boolean H;
    public b D;
    public WAGamePanelInputEditText E;
    public View.OnClickListener F;

    public d(Context context, boolean z16) {
        super(context, null, z16);
    }

    public static d N(View view) {
        return (d) view.getRootView().findViewById(R.id.f39856x1);
    }

    public static d O(View view, boolean z16) {
        g1 g1VarD = g1.d(view);
        g1.e(view);
        t3 t3VarY = t3.y(view);
        if (t3VarY != null && (t3VarY.getParent() instanceof ViewGroup)) {
            ((ViewGroup) t3VarY.getParent()).removeView(t3VarY);
        }
        d dVarN = N(view);
        if (H != z16 && dVarN != null) {
            g1VarD.removeView(dVarN);
            dVarN = null;
        }
        H = z16;
        if (dVarN == null) {
            dVarN = view instanceof d ? (d) view : new d(view.getContext(), z16);
            g1VarD.a(dVarN, false);
        }
        return dVarN;
    }

    public static void setGameInputEditBarLayoutFactory(c cVar) {
        G = cVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t3
    public void C() {
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    @Override // com.tencent.mm.plugin.appbrand.widget.input.t3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D() {
        /*
            r11 = this;
            pd.b r0 = r11.D
            android.view.View r0 = r0.b()
            com.tencent.luggage.game.widget.input.WAGamePanelInputEditText r1 = r11.E
            int r1 = r1.getInputType()
            r1 = r1 & 2
            r2 = 1
            r9 = 0
            if (r1 <= 0) goto L14
            r1 = r2
            goto L15
        L14:
            r1 = r9
        L15:
            if (r1 != 0) goto L34
            com.tencent.luggage.game.widget.input.WAGamePanelInputEditText r1 = r11.E
            int r1 = r1.getInputType()
            r3 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r3
            if (r1 <= 0) goto L23
            goto L24
        L23:
            r2 = r9
        L24:
            if (r2 != 0) goto L34
            android.widget.ImageButton r1 = r11.f86415s
            if (r1 == 0) goto L31
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L31
            goto L34
        L31:
            r1 = 8
            goto L35
        L34:
            r1 = r9
        L35:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.lang.ThreadLocal r2 = je0.c.f279565a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r10.add(r1)
            java.util.Collections.reverse(r10)
            java.lang.Object[] r2 = r10.toArray()
            java.lang.String r3 = "com/tencent/luggage/game/widget/input/WAGameInputPanel"
            java.lang.String r4 = "onPreShow"
            java.lang.String r5 = "()V"
            java.lang.String r6 = "android/view/View_EXEC_"
            java.lang.String r7 = "setVisibility"
            java.lang.String r8 = "(I)V"
            r1 = r0
            ie0.a.d(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r1 = r10.get(r9)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r0.setVisibility(r1)
            java.lang.String r2 = "com/tencent/luggage/game/widget/input/WAGameInputPanel"
            java.lang.String r3 = "onPreShow"
            java.lang.String r4 = "()V"
            java.lang.String r5 = "android/view/View_EXEC_"
            java.lang.String r6 = "setVisibility"
            java.lang.String r7 = "(I)V"
            r1 = r0
            ie0.a.f(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pd.d.D():void");
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t3
    public void E() {
        O(this, H);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t3
    public void I() {
        w4 w4Var = this.f86421y;
        if (w4Var.getHostActivity() != null) {
            try {
                k2 k2Var = (k2) g1.d(this).getOnLayoutListener();
                Activity hostActivity = w4Var.getHostActivity();
                boolean z16 = false;
                if (hostActivity != null && hostActivity.isInMultiWindowMode()) {
                    w4Var.getHostActivity().getWindow().setSoftInputMode(16);
                    k2Var.i(1);
                } else {
                    Activity hostActivity2 = w4Var.getHostActivity();
                    if ((hostActivity2 instanceof Activity) && hostActivity2.getResources().getConfiguration().orientation == 2) {
                        z16 = true;
                    }
                    if (z16) {
                        w4Var.getHostActivity().getWindow().setSoftInputMode(16);
                        k2Var.i(1);
                    } else {
                        w4Var.getHostActivity().getWindow().setSoftInputMode(48);
                        k2Var.i(2);
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.WAGameInputPanel", "show() fix SoftInputMode for game, get exception:%s", e16);
            }
        }
        WAGamePanelInputEditText wAGamePanelInputEditText = this.E;
        this.f86419w = wAGamePanelInputEditText;
        wAGamePanelInputEditText.requestFocus();
        super.I();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t3
    public void L() {
        this.D.a(false);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t3, com.tencent.mm.plugin.appbrand.widget.input.j2
    public void a(boolean z16) {
        super.a(z16);
        if (z16) {
            return;
        }
        m.b(this.f86421y.getHostActivity()).e();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t3, com.tencent.mm.plugin.appbrand.widget.input.j2
    public void d(int i16) {
        WindowInsets windowInsetsB;
        if (i16 > 0 && 2 == ((k2) g1.d(this).getOnLayoutListener()).f86256a) {
            Activity hostActivity = this.f86421y.getHostActivity();
            if (ma.j(hostActivity) && (windowInsetsB = ck.b(hostActivity)) != null) {
                i16 += Build.VERSION.SDK_INT >= 30 ? windowInsetsB.getInsets(WindowInsets.Type.navigationBars()).bottom : windowInsetsB.getStableInsetBottom();
            }
        }
        super.d(i16);
    }

    public void setOnConfirmClickListener(View.OnClickListener onClickListener) {
        this.F = onClickListener;
    }

    public void setOnEmoticonOperationListener(t tVar) {
        o oVar = this.f86412p;
        if (oVar != null) {
            oVar.setOnEmoticonOperationListener(tVar);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t3
    public final int u() {
        return R.id.f39856x1;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t3
    public View x() {
        b bVar = new b(getContext());
        this.E = (WAGamePanelInputEditText) bVar.findViewById(R.id.f41607gl4);
        bVar.b().setOnClickListener(new a(this));
        this.f86419w = this.E;
        this.f86415s = H(bVar);
        boolean z16 = this.f86416t;
        View viewFindViewById = bVar.findViewById(R.id.f43193n15);
        if (viewFindViewById != null) {
            int i16 = z16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/luggage/game/widget/input/WAGameInputPanel$EditBar", "setSmileySwitchBtnVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/luggage/game/widget/input/WAGameInputPanel$EditBar", "setSmileySwitchBtnVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        Context context = getContext();
        LinearLayout linearLayout = (LinearLayout) bVar.findViewById(R.id.f41605gl2);
        WeImageButton weImageButton = (WeImageButton) bVar.findViewById(R.id.f43193n15);
        if (H) {
            linearLayout.setBackground(is4.a.i(context, R.color.f35356x));
            weImageButton.setIconColor(is4.a.d(context, R.color.BW_100_Alpha_0_8));
        } else {
            linearLayout.setBackground(is4.a.i(context, R.color.BW_97));
            weImageButton.setIconColor(is4.a.d(context, R.color.FG_0));
        }
        this.D = bVar;
        return bVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t3
    public WAGamePanelInputEditText getAttachedEditText() {
        return (WAGamePanelInputEditText) super.getAttachedEditText();
    }
}
