package t42;

import ah0.v;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.feed.component.FinderBaseCarouseCardJumperObserver$feedChangeListener$1;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.tmassistantsdk.downloadservice.Downloads;
import dl.ka;
import dz0.qa;
import f12.a1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import t42.d5;
import t42.v5;
import wq4.fc0;
import wq4.j71;
import wq4.pt4;
import wq4.rv1;
import wq4.w26;
import y42.l0;

/* loaded from: classes2.dex */
public abstract class v5 extends b52.h {

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f361318v = oh5.h.a(p5.f361162d);

    /* renamed from: w, reason: collision with root package name */
    public final FinderBaseCarouseCardJumperObserver$feedChangeListener$1 f361319w;

    /* renamed from: x, reason: collision with root package name */
    public kotlinx.coroutines.q2 f361320x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f361321y;

    /* renamed from: z, reason: collision with root package name */
    public static final Object f361317z = new Object();
    public static final Object A = new Object();

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.finder.feed.component.FinderBaseCarouseCardJumperObserver$feedChangeListener$1] */
    public v5() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f361319w = new IListener<FeedUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.component.FinderBaseCarouseCardJumperObserver$feedChangeListener$1
            {
                this.__eventId = 439877283;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                l0 l0Var;
                FinderJumpInfo finderJumpInfo;
                NativeInfo native_info;
                FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
                o.g(event, "event");
                ka kaVar = event.f51600g;
                if (kaVar.f213390b == 11) {
                    qa qaVar = (qa) n0.c(qa.class);
                    String username = kaVar.f213395g;
                    o.f(username, "username");
                    for (String str : ((a1) qaVar).vb(username)) {
                        v5 v5Var = this.f100644d;
                        l0 l0Var2 = v5Var.f12658g;
                        if (((l0Var2 == null || (finderJumpInfo = l0Var2.f429607a) == null || (native_info = finderJumpInfo.getNative_info()) == null || native_info.getNative_type() != 34) ? false : true) && (l0Var = v5Var.f12658g) != null) {
                            qa qaVar2 = (qa) n0.c(qa.class);
                            String string = v5Var.N(str, l0Var).getString(4);
                            if (string == null) {
                                string = "";
                            }
                            rv1 rv1VarIa = ((a1) qaVar2).Ia(str, string);
                            if (rv1VarIa != null) {
                                v.V(new d5(v5Var, rv1VarIa, l0Var));
                            }
                        }
                    }
                }
                return true;
            }
        };
    }

    public static final void S(rv1 rv1Var, String str, v5 v5Var, y42.l0 l0Var, Context context, int i16, View view) {
        int i17;
        rv1Var.set(1, Integer.valueOf(i16 == 1 ? 0 : 1));
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        String string = rv1Var.getString(4);
        kotlin.jvm.internal.o.d(string);
        rg0.j1.d().g(qa.wg((qa) mVarC, str, string, i16, null, null, 11, null, null, null, null, null, null, 4048, null));
        qa qaVar = (qa) bv4.n0.c(qa.class);
        String string2 = rv1Var.getString(4);
        if (string2 == null) {
            string2 = "";
        }
        if (((f12.a1) qaVar).Ia(str, string2) == null) {
            qa qaVar2 = (qa) bv4.n0.c(qa.class);
            String string3 = rv1Var.getString(4);
            ((f12.a1) qaVar2).da(str, string3 != null ? string3 : "", rv1Var);
            i17 = 1;
        } else {
            qa qaVar3 = (qa) bv4.n0.c(qa.class);
            String string4 = rv1Var.getString(4);
            rv1 rv1VarIa = ((f12.a1) qaVar3).Ia(str, string4 != null ? string4 : "");
            i17 = 1;
            if (rv1VarIa != null) {
                rv1VarIa.set(1, Integer.valueOf(rv1Var.getInteger(1)));
            }
        }
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((p62.b4) ((pp2.h7) zVar.a((AppCompatActivity) context).c(pp2.h7.class))).f324651d.v0(str);
        v5Var.T(rv1Var, l0Var, view);
        if (rv1Var.getInteger(i17) == 0) {
            String string5 = context.getString(R.string.e0j);
            kotlin.jvm.internal.o.f(string5, "getString(...)");
            tw4.u7.m(context, string5);
        }
    }

    @Override // b52.h
    public void B(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        dead();
        super.B(holder);
    }

    public final void F(View jumpView, pt4 pt4Var, pt4 pt4Var2) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        if (pt4Var == null || pt4Var2 == null || (viewGroup = (ViewGroup) jumpView.findViewById(R.id.ft_)) == null || (viewGroup2 = (ViewGroup) jumpView.findViewById(R.id.ft8)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewGroup2, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver", "originalExpandAnimate", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewGroup2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewGroup2, "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver", "originalExpandAnimate", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(viewGroup2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver", "originalExpandAnimate", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewGroup2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(viewGroup2, "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver", "originalExpandAnimate", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ah0.v.b(viewGroup2, new m5(this, jumpView, viewGroup, viewGroup2));
    }

    public final void G(View view, float f16, float f17, long j16) {
        kotlin.jvm.internal.o.g(view, "view");
        ValueAnimator duration = ValueAnimator.ofFloat(f16, f17).setDuration(j16);
        duration.setInterpolator(new LinearInterpolator());
        duration.addUpdateListener(new z4(view));
        duration.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0728  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x072b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x040f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void H(com.tencent.mm.plugin.finder.model.BaseFinderFeed r37, c75.s0 r38, android.view.View r39, y42.l0 r40, java.lang.String r41, wq4.pt4 r42, boolean r43) {
        /*
            Method dump skipped, instructions count: 2350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.v5.H(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0, android.view.View, y42.l0, java.lang.String, wq4.pt4, boolean):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(25:14|(1:16)(1:17)|18|(1:20)(20:22|(3:24|(1:26)(2:27|(1:30))|31)|38|120|39|(1:41)(1:42)|43|(1:45)(1:46)|50|(1:52)(1:53)|54|(1:60)(1:59)|(1:62)(3:63|(1:65)|66)|(3:68|(1:70)|(1:72))|73|(1:78)(1:77)|(1:80)(5:82|(1:87)(1:86)|(3:89|(1:91)(1:92)|(1:94))|95|(7:97|(1:100)|(1:103)|(1:106)|(1:108)|(1:110)|(2:112|122)(1:121))(3:113|(1:116)|(2:118|119)(1:123)))|81|95|(0)(0))|21|(1:33)(2:34|(1:36))|37|38|120|39|(0)(0)|43|(0)(0)|50|(0)(0)|54|(2:56|60)(0)|(0)(0)|(0)|73|(2:75|78)(0)|(0)(0)|81|95|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x02a2, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x02a3, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n(r10, r0, "parse color crash2, button_bg_color=" + r39.getString(4) + "\uff0c button_font_color=" + r39.getString(7), new java.lang.Object[0]);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0255 A[Catch: all -> 0x02a2, TryCatch #0 {all -> 0x02a2, blocks: (B:39:0x024b, B:41:0x0255, B:43:0x026f, B:45:0x0279, B:46:0x0290, B:42:0x0261), top: B:120:0x024b }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0261 A[Catch: all -> 0x02a2, TryCatch #0 {all -> 0x02a2, blocks: (B:39:0x024b, B:41:0x0255, B:43:0x026f, B:45:0x0279, B:46:0x0290, B:42:0x0261), top: B:120:0x024b }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0279 A[Catch: all -> 0x02a2, TryCatch #0 {all -> 0x02a2, blocks: (B:39:0x024b, B:41:0x0255, B:43:0x026f, B:45:0x0279, B:46:0x0290, B:42:0x0261), top: B:120:0x024b }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0290 A[Catch: all -> 0x02a2, TRY_LEAVE, TryCatch #0 {all -> 0x02a2, blocks: (B:39:0x024b, B:41:0x0255, B:43:0x026f, B:45:0x0279, B:46:0x0290, B:42:0x0261), top: B:120:0x024b }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0610  */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void I(com.tencent.mm.plugin.finder.model.BaseFinderFeed r35, c75.s0 r36, android.view.View r37, y42.l0 r38, wq4.pt4 r39, java.lang.String r40) {
        /*
            Method dump skipped, instructions count: 1703
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.v5.I(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0, android.view.View, y42.l0, wq4.pt4, java.lang.String):void");
    }

    public final void J(y42.l0 jumpInfoEx, View jumpView) {
        String string;
        kotlin.jvm.internal.o.g(jumpInfoEx, "jumpInfoEx");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        if (P(jumpInfoEx)) {
            TextView textView = (TextView) jumpView.findViewById(R.id.eex);
            View viewFindViewById = jumpView.findViewById(R.id.eet);
            WeImageView weImageView = (WeImageView) jumpView.findViewById(R.id.lte);
            pt4 pt4VarL = L(jumpInfoEx);
            String string2 = pt4VarL != null ? pt4VarL.getString(4) : null;
            if (string2 == null || string2.length() == 0) {
                viewFindViewById.setBackgroundColor(jumpView.getContext().getColor(R.color.BW_100_Alpha_0_8));
            }
            string = pt4VarL != null ? pt4VarL.getString(7) : null;
            if (string == null || string.length() == 0) {
                weImageView.setIconColor(jumpView.getContext().getColor(R.color.UN_BW_0_Alpha_0_9));
                textView.setTextColor(jumpView.getContext().getColor(R.color.UN_BW_0_Alpha_0_9));
                return;
            }
            return;
        }
        TextView textView2 = (TextView) jumpView.findViewById(R.id.eew);
        WeImageView weImageView2 = (WeImageView) jumpView.findViewById(R.id.ltf);
        View viewFindViewById2 = jumpView.findViewById(R.id.ees);
        pt4 pt4VarO = O(jumpInfoEx);
        String string3 = pt4VarO != null ? pt4VarO.getString(4) : null;
        if (string3 == null || string3.length() == 0) {
            viewFindViewById2.setBackgroundColor(jumpView.getContext().getColor(R.color.BW_100_Alpha_0_8));
        }
        string = pt4VarO != null ? pt4VarO.getString(7) : null;
        if (string == null || string.length() == 0) {
            weImageView2.setIconColor(jumpView.getContext().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView2.setTextColor(jumpView.getContext().getColor(R.color.UN_BW_0_Alpha_0_9));
        }
    }

    public final String K(Context context, long j16) {
        kotlin.jvm.internal.o.g(context, "context");
        long j17 = Downloads.MAX_RETYR_AFTER;
        long j18 = j16 / j17;
        long j19 = 3600000;
        long j26 = (j16 % j17) / j19;
        long j27 = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        long j28 = (j16 % j19) / j27;
        long j29 = (j16 % j27) / 1000;
        String str = "";
        if (j18 > 0) {
            str = "" + context.getResources().getString(R.string.db8, String.valueOf(j18));
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        String str2 = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j26), Long.valueOf(j28), Long.valueOf(j29)}, 3));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        sb6.append(str2);
        return sb6.toString();
    }

    public final pt4 L(y42.l0 infoEx) {
        Object next;
        fc0 fc0Var;
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        LinkedList<w26> style = infoEx.f429607a.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((w26) next).getInteger(2) == 24) {
                break;
            }
        }
        w26 w26Var = (w26) next;
        if (w26Var == null || (fc0Var = (fc0) w26Var.getCustom(32)) == null) {
            return null;
        }
        return (pt4) fc0Var.getCustom(1);
    }

    public final int M(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return (int) ((qg.a(context).f196354a * 0.6d) - context.getResources().getDimensionPixelSize(R.dimen.f36541dl));
    }

    public final rv1 N(String username, y42.l0 infoEx) {
        String necessary_params;
        JSONObject jSONObject;
        byte[] bytes;
        com.tencent.mm.protobuf.g necessary_params_bytes;
        com.tencent.mm.protobuf.g necessary_params_bytes2;
        boolean z16;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        FinderJumpInfo finderJumpInfo = infoEx.f429607a;
        NativeInfo native_info = finderJumpInfo.getNative_info();
        if (native_info == null || (necessary_params = native_info.getNecessary_params()) == null) {
            necessary_params = "";
        }
        try {
            jSONObject = new JSONObject(necessary_params);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.JumperUtils", e16.getMessage(), null);
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        rv1 rv1Var = new rv1();
        try {
            z16 = true;
            if (!jSONObject.has("live_notice_info")) {
                z16 = false;
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e17);
        }
        String string = z16 ? jSONObject.getString("live_notice_info") : null;
        if (string != null) {
            bytes = string.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        } else {
            bytes = null;
        }
        if (bytes != null) {
            try {
                rv1Var.parseFrom(bytes);
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e18);
            }
        }
        NativeInfo native_info2 = finderJumpInfo.getNative_info();
        if (((native_info2 == null || (necessary_params_bytes2 = native_info2.getNecessary_params_bytes()) == null) ? 0 : necessary_params_bytes2.f181696a.length) > 0) {
            j71 j71Var = new j71();
            NativeInfo native_info3 = finderJumpInfo.getNative_info();
            byte[] bArrG = (native_info3 == null || (necessary_params_bytes = native_info3.getNecessary_params_bytes()) == null) ? null : necessary_params_bytes.g();
            if (bArrG != null) {
                try {
                    j71Var.parseFrom(bArrG);
                } catch (Exception e19) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e19);
                }
            }
            rv1 rv1Var2 = new rv1();
            com.tencent.mm.protobuf.g byteString = j71Var.getByteString(0);
            byte[] bArrG2 = byteString != null ? byteString.g() : null;
            if (bArrG2 != null) {
                try {
                    rv1Var2.parseFrom(bArrG2);
                } catch (Exception e26) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e26);
                }
            }
            rv1Var = rv1Var2;
        }
        qa qaVar = (qa) bv4.n0.c(qa.class);
        String string2 = rv1Var.getString(4);
        rv1 rv1VarIa = ((f12.a1) qaVar).Ia(username, string2 != null ? string2 : "");
        return rv1VarIa != null ? rv1VarIa : rv1Var;
    }

    public final pt4 O(y42.l0 infoEx) {
        Object next;
        fc0 fc0Var;
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        LinkedList<w26> style = infoEx.f429607a.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((w26) next).getInteger(2) == 24) {
                break;
            }
        }
        w26 w26Var = (w26) next;
        if (w26Var == null || (fc0Var = (fc0) w26Var.getCustom(32)) == null) {
            return null;
        }
        return (pt4) fc0Var.getCustom(0);
    }

    public final boolean P(y42.l0 jumpInfoEx) {
        kotlin.jvm.internal.o.g(jumpInfoEx, "jumpInfoEx");
        z7 z7Var = jumpInfoEx.f429606J;
        return z7Var != null && z7Var.f361406c == 2;
    }

    public final void Q(String str, View iconLayout, WeImageView iconView) {
        kotlin.jvm.internal.o.g(iconLayout, "iconLayout");
        kotlin.jvm.internal.o.g(iconView, "iconView");
        if (x8.K0(str)) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(iconLayout, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver", "loadImage", "(Ljava/lang/String;Landroid/view/View;Lcom/tencent/mm/ui/widget/imageview/WeImageView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            iconLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(iconLayout, "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver", "loadImage", "(Ljava/lang/String;Landroid/view/View;Lcom/tencent/mm/ui/widget/imageview/WeImageView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(iconLayout, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver", "loadImage", "(Ljava/lang/String;Landroid/view/View;Lcom/tencent/mm/ui/widget/imageview/WeImageView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        iconLayout.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(iconLayout, "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver", "loadImage", "(Ljava/lang/String;Landroid/view/View;Lcom/tencent/mm/ui/widget/imageview/WeImageView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        oe2.p1 p1Var = oe2.p1.f319052a;
        gj0.c cVarB = p1Var.e().b(new oe2.z3(str, f40.f119622f), p1Var.h(oe2.o1.C));
        f5 f5Var = new f5(this, iconLayout);
        cVarB.getClass();
        cVarB.f247285d = f5Var;
        cVarB.f247291j = new g5(this, iconLayout);
        cVarB.f247290i = new h5(this, iconLayout);
        cVarB.c(iconView);
    }

    public final void R(y42.l0 jumpInfoEx, View jumpView, String username, rv1 liveNoticeInfo) {
        kotlin.jvm.internal.o.g(jumpInfoEx, "jumpInfoEx");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(liveNoticeInfo, "liveNoticeInfo");
        if (liveNoticeInfo.getInteger(1) == 0) {
            Context context = jumpView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            i5 i5Var = new i5(jumpView, liveNoticeInfo, username, this, jumpInfoEx);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
            i1Var.f198461i = new j5(context);
            i1Var.f198469q = new k5(jumpInfoEx, this, jumpView, i5Var);
            i1Var.u();
            return;
        }
        Context context2 = jumpView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        S(liveNoticeInfo, username, this, jumpInfoEx, context2, 1, jumpView);
        rv1 rv1VarN = N(username, jumpInfoEx);
        bv4.m mVarC = bv4.n0.c(y00.w0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        y00.w0 w0Var = (y00.w0) mVarC;
        yc2.n4 n4Var = yc2.n4.f434173f;
        Context context3 = jumpView.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context3 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        String strValueOf = String.valueOf(((jz) zVar.a((AppCompatActivity) context3).a(jz.class)).f126830m);
        String string = rv1VarN.getString(3);
        if (string == null) {
            string = "";
        }
        String str = string;
        String string2 = rv1VarN.getString(4);
        BaseFinderFeed baseFinderFeed = jumpInfoEx.f429616f;
        long itemId = baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L;
        Context context4 = jumpView.getContext();
        kotlin.jvm.internal.o.e(context4, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        y00.w0.f4(w0Var, n4Var, username, 0L, 0, strValueOf, null, null, null, null, str, null, string2, null, itemId, ((jz) d05.z.f207384a.a((MMActivity) context4).a(jz.class)).J3().getInteger(5), null, 38368, null);
    }

    public final void T(rv1 rv1Var, y42.l0 l0Var, View view) {
        View viewFindViewById = P(l0Var) ? view.findViewById(R.id.lte) : view.findViewById(R.id.ltf);
        TextView textView = P(l0Var) ? (TextView) view.findViewById(R.id.eex) : (TextView) view.findViewById(R.id.eew);
        if (rv1Var.getInteger(1) == 0) {
            textView.setText(textView.getContext().getResources().getString(R.string.cs7));
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver", "refreshBtnStatus", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveNoticeInfo;Lcom/tencent/mm/plugin/finder/feed/jumper/FinderJumpInfoEx;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver", "refreshBtnStatus", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveNoticeInfo;Lcom/tencent/mm/plugin/finder/feed/jumper/FinderJumpInfoEx;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (P(l0Var)) {
            textView.setText(textView.getContext().getResources().getString(R.string.dkt));
        } else {
            textView.setText(textView.getContext().getResources().getString(R.string.cs6));
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver", "refreshBtnStatus", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveNoticeInfo;Lcom/tencent/mm/plugin/finder/feed/jumper/FinderJumpInfoEx;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver", "refreshBtnStatus", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveNoticeInfo;Lcom/tencent/mm/plugin/finder/feed/jumper/FinderJumpInfoEx;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0437 A[PHI: r0
  0x0437: PHI (r0v9 java.lang.String) = (r0v6 java.lang.String), (r0v8 java.lang.String), (r0v12 java.lang.String) binds: [B:211:0x045d, B:204:0x044b, B:195:0x0434] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01fa A[PHI: r5
  0x01fa: PHI (r5v11 int) = (r5v10 int), (r5v12 int) binds: [B:84:0x0201, B:81:0x01f8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String U(android.content.Context r29, android.widget.TextView r30, android.widget.LinearLayout r31, y42.l0 r32, int r33) {
        /*
            Method dump skipped, instructions count: 1136
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.v5.U(android.content.Context, android.widget.TextView, android.widget.LinearLayout, y42.l0, int):java.lang.String");
    }

    public final void V(TextView textView, CharSequence charSequence, boolean z16) throws Resources.NotFoundException {
        if (textView == null) {
            return;
        }
        if (z16) {
            pp2.w5 w5Var = (pp2.w5) bv4.n0.c(pp2.w5.class);
            if (charSequence == null) {
                charSequence = "";
            }
            charSequence = ((jk2.m0) w5Var).Ra(charSequence, (int) textView.getTextSize(), true);
        }
        textView.setText(charSequence);
        textView.setVisibility(x8.J0(textView.getText()) ? 8 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object] */
    public final void W(c75.s0 s0Var, View view, String str) {
        w26 next;
        y42.l0 l0Var = this.f12658g;
        if (l0Var == null) {
            i2 i2Var = (i2) this;
            StringBuilder sb6 = new StringBuilder("startAsyncLodPolling: jump info is null, source=");
            sb6.append(str);
            sb6.append(", feedId=");
            Object obj = s0Var.f20435i;
            sf2.j5 j5Var = obj instanceof sf2.j5 ? (sf2.j5) obj : null;
            sb6.append(ah0.v.t(j5Var != null ? j5Var.getItemId() : 0L));
            com.tencent.mm.sdk.platformtools.m2.e(i2Var.B, sb6.toString(), null);
            return;
        }
        w26 w26Var = this.f12660i;
        if (w26Var == null) {
            LinkedList<w26> style = l0Var.f429607a.getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            Iterator it = style.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = 0;
                    break;
                } else {
                    next = it.next();
                    if (((w26) next).getInteger(2) == 24) {
                        break;
                    }
                }
            }
            w26Var = next;
        }
        w26 w26Var2 = w26Var;
        if (w26Var2 != null) {
            String str2 = "startAsyncLodPolling: source=" + str + ", async_load_info_time_interval=" + w26Var2.getInteger(35);
            String str3 = ((i2) this).B;
            com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
            if (w26Var2.getInteger(35) <= 0) {
                return;
            }
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            j7 j7Var = (j7) zVar.a((AppCompatActivity) context).e(j7.class);
            com.tencent.mm.sdk.platformtools.q3 q3Var = j7Var != null ? j7Var.f360771e : null;
            Object obj2 = A;
            if (q3Var != null) {
                q3Var.removeCallbacksAndMessages(obj2);
            }
            Object obj3 = s0Var.f20435i;
            BaseFinderFeed baseFinderFeed = obj3 instanceof BaseFinderFeed ? (BaseFinderFeed) obj3 : null;
            if (baseFinderFeed == null) {
                return;
            }
            this.f361321y = true;
            long integer = (w26Var2.getInteger(35) * 1000) - (SystemClock.elapsedRealtime() - l0Var.f429609b);
            com.tencent.mm.sdk.platformtools.q3 q3Var2 = q3Var;
            t5 t5Var = new t5(l0Var, baseFinderFeed, w26Var2, view, this, s0Var, w26Var2, str);
            com.tencent.mm.sdk.platformtools.m2.j(str3, "startAsyncLodPolling: source=" + str + ", postDelay=" + integer + ", scene=" + w26Var2.getInteger(36), null);
            if (integer <= 0) {
                t5Var.run();
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis() + integer;
            if (q3Var2 != null) {
                q3Var2.postAtTime(t5Var, obj2, jUptimeMillis);
            }
        }
    }

    public void X(c75.s0 holder, View jumpView, String source) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(source, "source");
        y42.l0 l0Var = this.f12658g;
        if (l0Var == null) {
            i2 i2Var = (i2) this;
            StringBuilder sb6 = new StringBuilder("startCarouselDesc: jump info is null, source=");
            sb6.append(source);
            sb6.append(", feedId=");
            Object obj = holder.f20435i;
            sf2.j5 j5Var = obj instanceof sf2.j5 ? (sf2.j5) obj : null;
            sb6.append(ah0.v.t(j5Var != null ? j5Var.getItemId() : 0L));
            com.tencent.mm.sdk.platformtools.m2.e(i2Var.B, sb6.toString(), null);
            return;
        }
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        j7 j7Var = (j7) zVar.a((AppCompatActivity) context).e(j7.class);
        com.tencent.mm.sdk.platformtools.q3 q3Var = j7Var != null ? j7Var.f360771e : null;
        Object obj2 = f361317z;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(obj2);
        }
        ViewGroup viewGroup = (ViewGroup) jumpView.findViewById(R.id.ft8);
        if (viewGroup == null) {
            return;
        }
        if (viewGroup.getVisibility() != 0) {
            com.tencent.mm.sdk.platformtools.m2.j(((i2) this).B, "startCarouselDesc: has not shown big card, source=".concat(source), null);
            return;
        }
        int size = l0Var.f429610b0.size();
        if (size >= 2) {
            long jUptimeMillis = SystemClock.uptimeMillis() + 3000;
            if (q3Var != null) {
                q3Var.postAtTime(new u5(this, holder, jumpView, source), obj2, jUptimeMillis);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(((i2) this).B, "startCarouselDesc: descSize=" + size + ", source=" + source, null);
    }

    public final void Y(Context context, String str) {
        com.tencent.mm.sdk.platformtools.m2.j(((i2) this).B, "stopAsyncLoadPolling: source=" + str, null);
        this.f361321y = false;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        j7 j7Var = (j7) zVar.a((AppCompatActivity) context).e(j7.class);
        com.tencent.mm.sdk.platformtools.q3 q3Var = j7Var != null ? j7Var.f360771e : null;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(A);
        }
    }

    public void Z(Context context, String source) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(source, "source");
        com.tencent.mm.sdk.platformtools.m2.j(((i2) this).B, "stopCarouselDesc: source=".concat(source), null);
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        j7 j7Var = (j7) zVar.a((AppCompatActivity) context).e(j7.class);
        com.tencent.mm.sdk.platformtools.q3 q3Var = j7Var != null ? j7Var.f360771e : null;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(f361317z);
        }
        kotlinx.coroutines.q2 q2Var = this.f361320x;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }

    @Override // b52.h
    public hj2.a i(FinderJumpInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        return info.getBusiness_type() == 2 ? info.getExt_type() == 3 ? hj2.a.f262118h : hj2.a.f262120m : super.i(info);
    }

    @Override // b52.h
    public void p(BaseFinderFeed feed, c75.s0 holder, View jumpView, y42.l0 infoEx, String source) {
        FinderItem feedObject;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(source, "source");
        super.p(feed, holder, jumpView, infoEx, source);
        c75.c cVar = (c75.c) holder.f20435i;
        String str = null;
        BaseFinderFeed baseFinderFeed = cVar instanceof BaseFinderFeed ? (BaseFinderFeed) cVar : null;
        if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null) {
            str = feedObject.field_username;
        }
        String str2 = str == null ? "" : str;
        rv1 rv1VarN = N(str2, infoEx);
        bv4.m mVarC = bv4.n0.c(y00.w0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        y00.w0 w0Var = (y00.w0) mVarC;
        yc2.n4 n4Var = yc2.n4.f434172e;
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        String strValueOf = String.valueOf(((jz) zVar.a((AppCompatActivity) context).a(jz.class)).f126830m);
        String string = rv1VarN.getString(3);
        String str3 = string != null ? string : "";
        String string2 = rv1VarN.getString(4);
        BaseFinderFeed baseFinderFeed2 = infoEx.f429616f;
        long itemId = baseFinderFeed2 != null ? baseFinderFeed2.getItemId() : 0L;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        y00.w0.f4(w0Var, n4Var, str2, 0L, 0, strValueOf, null, null, null, null, str3, null, string2, null, itemId, ((jz) d05.z.f207384a.a((MMActivity) context).a(jz.class)).J3().getInteger(5), null, 38368, null);
    }

    @Override // b52.h
    public void u(c75.s0 holder, View jumpView, y42.l0 infoEx) throws JSONException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        Context context = holder.f20431e;
        kotlinx.coroutines.q2 q2VarD = null;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        boolean z16 = false;
        if (mMActivity != null && !mMActivity.isPaused()) {
            z16 = true;
        }
        if (z16) {
            alive();
        }
        super.u(holder, jumpView, infoEx);
        X(holder, jumpView, "onJumpViewFocus");
        W(holder, jumpView, "onJumpViewFocus");
        kotlinx.coroutines.q2 q2Var = this.f361320x;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.x0 x0Var = holder.f20430d;
        if (x0Var != null) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            q2VarD = kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new l5(this, jumpView, holder, null), 2, null);
        }
        this.f361320x = q2VarD;
    }

    @Override // b52.h
    public void v(c75.s0 holder, View jumpView, y42.l0 infoEx) throws JSONException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        dead();
        super.v(holder, jumpView, infoEx);
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Z(context, "onJumpViewUnFocus");
        Context context2 = jumpView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        Y(context2, "onJumpViewUnFocus");
        kotlinx.coroutines.q2 q2Var = this.f361320x;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }

    @Override // b52.h
    public void w(View jumpView, y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        dead();
        super.w(jumpView, infoEx);
        Context context = jumpView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Z(context, "onPause");
        Context context2 = jumpView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        Y(context2, "onPause");
        kotlinx.coroutines.q2 q2Var = this.f361320x;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }
}
