package y62;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.view.FakeEditText;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import com.tencent.mm.view.MMPAGView;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Pattern;
import wq4.q56;
import wq4.s56;

/* loaded from: classes3.dex */
public final class ti extends d72.b implements d72.e {
    public final LinkedList A;
    public final oh5.g B;
    public final oh5.g C;
    public final oh5.g D;
    public final oh5.g E;
    public com.tencent.mm.ui.tools.z3 F;
    public boolean G;

    /* renamed from: m */
    public final String f431805m;

    /* renamed from: n */
    public z52.h f431806n;

    /* renamed from: o */
    public RelativeLayout f431807o;

    /* renamed from: p */
    public LiveBottomSheetPanel f431808p;

    /* renamed from: q */
    public View f431809q;

    /* renamed from: r */
    public View f431810r;

    /* renamed from: s */
    public MMPAGView f431811s;

    /* renamed from: t */
    public TextView f431812t;

    /* renamed from: u */
    public TextView f431813u;

    /* renamed from: v */
    public TextView f431814v;

    /* renamed from: w */
    public LinearLayout f431815w;

    /* renamed from: x */
    public View f431816x;

    /* renamed from: y */
    public TextView f431817y;

    /* renamed from: z */
    public FakeEditText f431818z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti(LiveRoomControllerStore store) {
        s56 s56VarS0;
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431805m = "LiveGiftCustomTextController";
        z52.h hVar = this.f431806n;
        if (hVar != null && (s56VarS0 = hVar.S0()) != null) {
            s56VarS0.getInteger(12);
        }
        this.A = new LinkedList();
        this.B = oh5.h.a(new pi(this));
        this.C = oh5.h.a(new ni(this));
        this.D = oh5.h.a(new oi(this));
        this.E = oh5.h.a(new mi(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void N3(y62.ti r6) {
        /*
            java.util.LinkedList r0 = r6.A
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            r2 = 0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L46
            java.lang.Object r1 = r0.next()
            android.widget.TextView r1 = (android.widget.TextView) r1
            java.lang.CharSequence r5 = r1.getText()
            if (r5 == 0) goto L24
            int r5 = r5.length()
            if (r5 != 0) goto L22
            goto L24
        L22:
            r5 = r4
            goto L25
        L24:
            r5 = r3
        L25:
            if (r5 != 0) goto L44
            r5 = 2131305707(0x7f0924eb, float:1.8229592E38)
            java.lang.Object r1 = r1.getTag(r5)
            boolean r5 = r1 instanceof java.lang.Boolean
            if (r5 == 0) goto L35
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            goto L36
        L35:
            r1 = r2
        L36:
            if (r1 == 0) goto L41
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L3f
            goto L41
        L3f:
            r1 = r4
            goto L42
        L41:
            r1 = r3
        L42:
            if (r1 != 0) goto L6
        L44:
            r0 = r4
            goto L47
        L46:
            r0 = r3
        L47:
            android.view.View r1 = r6.f431810r
            if (r1 != 0) goto L4c
            goto L7d
        L4c:
            if (r0 == 0) goto L79
            z52.h r0 = r6.f431806n
            if (r0 == 0) goto L75
            wq4.r56 r0 = r0.field_switchSkinInfo
            if (r0 == 0) goto L75
            r5 = 3
            java.lang.String r0 = r0.getString(r5)
            if (r0 == 0) goto L75
            int r5 = r0.length()
            if (r5 <= 0) goto L65
            r5 = r3
            goto L66
        L65:
            r5 = r4
        L66:
            if (r5 == 0) goto L69
            r2 = r0
        L69:
            if (r2 == 0) goto L75
            java.lang.String r6 = r6.P3()
            boolean r6 = kotlin.jvm.internal.o.b(r2, r6)
            r6 = r6 ^ r3
            goto L76
        L75:
            r6 = r3
        L76:
            if (r6 == 0) goto L79
            goto L7a
        L79:
            r3 = r4
        L7a:
            r1.setEnabled(r3)
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.ti.N3(y62.ti):void");
    }

    public static final boolean O3(ti tiVar) {
        TextView textView;
        boolean z16;
        oh5.l lVar;
        LinkedList linkedList = tiVar.A;
        int size = linkedList.size();
        boolean z17 = true;
        int i16 = Integer.MAX_VALUE;
        boolean z18 = true;
        int i17 = 0;
        while (true) {
            int i18 = 2;
            if (i17 >= size) {
                break;
            }
            int i19 = 0 + i17;
            CharSequence text = ((TextView) linkedList.get(i17)).getText();
            kotlin.jvm.internal.o.f(text, "getText(...)");
            Character chW0 = wk5.p0.w0(text, 0);
            if (chW0 == null) {
                lVar = new oh5.l(Boolean.TRUE, 0);
            } else {
                boolean z19 = i19 == 0 ? z17 : false;
                q56 q56Var = qb2.w6.f335080r;
                if (!((q56Var == null || q56Var.getBoolean(0) != z17) ? false : z17)) {
                    char cCharValue = chW0.charValue();
                    if (!('\u4e00' <= cCharValue && cCharValue < '\u9fbc')) {
                        if (!Pattern.compile("[a-zA-Z]").matcher(String.valueOf(chW0.charValue())).matches()) {
                            if (!Pattern.compile("[0-9]").matcher(String.valueOf(chW0.charValue())).matches()) {
                                z16 = false;
                                i18 = 4;
                                lVar = new oh5.l(Boolean.valueOf(z16), Integer.valueOf(i18));
                            }
                        }
                    }
                    i18 = 4;
                    lVar = new oh5.l(Boolean.valueOf(z16), Integer.valueOf(i18));
                } else if (z19) {
                    char cCharValue2 = chW0.charValue();
                    z16 = '\u4e00' <= cCharValue2 && cCharValue2 < '\u9fbc';
                    lVar = new oh5.l(Boolean.valueOf(z16), Integer.valueOf(i18));
                } else {
                    if (!Pattern.compile("[a-zA-Z]").matcher(String.valueOf(chW0.charValue())).matches()) {
                        if (!Pattern.compile("[0-9]").matcher(String.valueOf(chW0.charValue())).matches()) {
                            z16 = false;
                            i18 = 3;
                            lVar = new oh5.l(Boolean.valueOf(z16), Integer.valueOf(i18));
                        }
                    }
                    i18 = 3;
                    lVar = new oh5.l(Boolean.valueOf(z16), Integer.valueOf(i18));
                }
            }
            Boolean bool = (Boolean) lVar.f319907d;
            if (bool.booleanValue()) {
                TextView textView2 = (TextView) ph5.n0.Y(linkedList, i19);
                if (textView2 != null) {
                    textView2.setTag(R.id.f01, Boolean.FALSE);
                    if (tiVar.R3(textView2)) {
                        textView2.setBackground(textView2.getContext().getDrawable(R.drawable.a3q));
                    } else {
                        textView2.setBackground(textView2.getContext().getDrawable(R.drawable.a3p));
                    }
                }
            } else {
                int iIntValue = ((Number) lVar.f319908e).intValue();
                if (iIntValue <= i16) {
                    i16 = iIntValue;
                }
                TextView textView3 = (TextView) ph5.n0.Y(linkedList, i19);
                if (textView3 != null) {
                    textView3.setTag(R.id.f01, Boolean.TRUE);
                    textView3.setBackground(textView3.getContext().getDrawable(R.drawable.a3o));
                }
            }
            z18 = z18 && bool.booleanValue();
            i17++;
            z17 = true;
        }
        if (!z18) {
            if (i16 == 2) {
                TextView textView4 = tiVar.f431817y;
                if (textView4 != null) {
                    textView4.setText(tiVar.B3().getString(R.string.dhl));
                }
            } else if (i16 == 3) {
                TextView textView5 = tiVar.f431817y;
                if (textView5 != null) {
                    textView5.setText(tiVar.B3().getString(R.string.dhk));
                }
            } else if (i16 == 4 && (textView = tiVar.f431817y) != null) {
                textView.setText(tiVar.B3().getString(R.string.dhj));
            }
            TextView textView6 = tiVar.f431817y;
            if (textView6 != null) {
                textView6.setTextColor(tiVar.B3().getResources().getColor(R.color.ac));
            }
            TextView textView7 = tiVar.f431817y;
            if (textView7 != null) {
                textView7.setVisibility(0);
            }
        } else if (tiVar.P3().length() < linkedList.size()) {
            TextView textView8 = tiVar.f431817y;
            if (textView8 != null) {
                textView8.setTextColor(tiVar.B3().getResources().getColor(R.color.BW_100_Alpha_0_3));
            }
            TextView textView9 = tiVar.f431817y;
            if (textView9 != null) {
                textView9.setText(tiVar.B3().getString(R.string.dhm));
            }
            TextView textView10 = tiVar.f431817y;
            if (textView10 != null) {
                textView10.setVisibility(0);
            }
        } else {
            TextView textView11 = tiVar.f431817y;
            if (textView11 != null) {
                textView11.setTextColor(tiVar.B3().getResources().getColor(R.color.BW_100_Alpha_0_3));
            }
            TextView textView12 = tiVar.f431817y;
            if (textView12 != null) {
                textView12.setVisibility(4);
            }
        }
        return z18;
    }

    public final String P3() {
        StringBuilder sb6 = new StringBuilder();
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            sb6.append(((TextView) it.next()).getText());
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final int Q3() {
        int i16 = 0;
        for (Object obj : this.A) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            if (R3((TextView) obj)) {
                return i16;
            }
            i16 = i17;
        }
        return 0;
    }

    public final boolean R3(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<this>");
        Object tag = textView.getTag(R.id.f02);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void S3(TextView textView) {
        for (TextView textView2 : this.A) {
            kotlin.jvm.internal.o.g(textView2, "<this>");
            textView2.setTag(R.id.f02, Boolean.FALSE);
            Object tag = textView2.getTag(R.id.f01);
            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
            if (!(bool == null || !bool.booleanValue())) {
                CharSequence text = textView2.getText();
                if (!(text == null || text.length() == 0)) {
                    textView2.setBackground(textView2.getContext().getDrawable(R.drawable.a3o));
                }
            }
            textView2.setBackground(textView2.getContext().getDrawable(R.drawable.a3p));
        }
        kotlin.jvm.internal.o.g(textView, "<this>");
        textView.setTag(R.id.f02, Boolean.TRUE);
        textView.setBackground(textView.getContext().getDrawable(R.drawable.a3q));
        FakeEditText fakeEditText = this.f431818z;
        if (fakeEditText != null) {
            fakeEditText.post(new bi(this, fakeEditText));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:494:0x02ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void T3(z52.h r14) {
        /*
            Method dump skipped, instructions count: 1070
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.ti.T3(z52.h):void");
    }

    public final void U3() {
        String strP3 = P3();
        MMPAGView mMPAGView = this.f431811s;
        if (mMPAGView != null) {
            mMPAGView.l("customText", strP3);
        }
    }

    @Override // d72.e
    public boolean onBackPress() {
        LiveBottomSheetPanel liveBottomSheetPanel = this.f431808p;
        if (!(liveBottomSheetPanel != null && liveBottomSheetPanel.isShowing)) {
            return false;
        }
        if (liveBottomSheetPanel != null) {
            LiveBottomSheetPanel.b(liveBottomSheetPanel, null, 1, null);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        View view = this.f431809q;
        if (view != null) {
            view.performClick();
        }
        com.tencent.mm.ui.tools.z3 z3Var = this.F;
        if (z3Var != null) {
            z3Var.d();
        }
        com.tencent.mm.ui.tools.z3 z3Var2 = this.F;
        if (z3Var2 != null) {
            z3Var2.f197543b = null;
        }
        this.F = null;
        this.f431807o = null;
        this.f431808p = null;
        this.f431809q = null;
        this.f431810r = null;
        this.f431811s = null;
        this.f431812t = null;
        this.f431813u = null;
        this.f431814v = null;
        this.f431815w = null;
        this.f431816x = null;
        this.f431817y = null;
        this.f431818z = null;
        this.A.clear();
    }
}
