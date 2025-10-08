package com.tencent.mm.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class MultiTalkRoomPopupNav extends LinearLayout {
    public static final /* synthetic */ int B = 0;
    public int A;

    /* renamed from: d */
    public LinearLayout f185416d;

    /* renamed from: e */
    public WeImageView f185417e;

    /* renamed from: f */
    public View f185418f;

    /* renamed from: g */
    public TextView f185419g;

    /* renamed from: h */
    public TextView f185420h;

    /* renamed from: i */
    public TextView f185421i;

    /* renamed from: m */
    public String f185422m;

    /* renamed from: n */
    public String f185423n;

    /* renamed from: o */
    public boolean f185424o;

    /* renamed from: p */
    public bf f185425p;

    /* renamed from: q */
    public af f185426q;

    /* renamed from: r */
    public LinearLayout f185427r;

    /* renamed from: s */
    public LinearLayout f185428s;

    /* renamed from: t */
    public LinearLayout f185429t;

    /* renamed from: u */
    public gl.y7 f185430u;

    /* renamed from: v */
    public View f185431v;

    /* renamed from: w */
    public View f185432w;

    /* renamed from: x */
    public View f185433x;

    /* renamed from: y */
    public nx4.c f185434y;

    /* renamed from: z */
    public ze f185435z;

    public MultiTalkRoomPopupNav(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185425p = bf.NotInTalking;
        this.f185430u = new wv0.j();
        e();
    }

    private void setDefaultBannerStyle(String str) {
        this.f185419g.setTextColor(getResources().getColor(R.color.zo));
        this.f185419g.setText(str);
        LinearLayout linearLayout = this.f185427r;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            this.f185419g.setVisibility(0);
            this.f185421i.setVisibility(8);
            this.f185420h.setVisibility(8);
            this.f185427r.setVisibility(8);
        }
    }

    private void setInvitingBannerStyle(String str) {
        this.f185420h.setTextColor(getResources().getColor(R.color.zo));
        this.f185420h.setText(str);
        this.f185419g.setVisibility(8);
        this.f185421i.setVisibility(0);
        this.f185420h.setVisibility(0);
        this.f185427r.setVisibility(8);
    }

    private void setInvitingBannerStyleWithText(String str) {
        throw null;
    }

    private void setTalkingBannerStyle(String str) {
        this.f185419g.setTextColor(getResources().getColor(R.color.zp));
        this.f185419g.setText(str);
        this.f185419g.setVisibility(0);
        this.f185421i.setVisibility(8);
        this.f185420h.setVisibility(8);
    }

    public void a() throws Resources.NotFoundException {
        int i16;
        String str = this.f185422m;
        if (str == null || this.f185423n == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkRoomPopupNav", "groupUserName or currentSenderUserName is null! groupUserName:" + this.f185422m + ",currentSenderUserName:" + this.f185423n, null);
            return;
        }
        boolean zE4 = com.tencent.mm.storage.d3.E4(str);
        bf bfVar = bf.Inviting;
        if (zE4 && !this.f185424o) {
            tw4.e1.r(getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.h2p), null);
            d();
            ((com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).e(this.f185422m);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[7];
            objArr[0] = 4;
            objArr[1] = Integer.valueOf(this.f185425p == bfVar ? 1 : 0);
            objArr[2] = 0;
            objArr[3] = 1;
            objArr[4] = this.f185422m;
            objArr[5] = Integer.valueOf(this.f185430u.field_roomId);
            objArr[6] = Long.valueOf(this.f185430u.field_roomKey);
            g0Var.c(13945, objArr);
            return;
        }
        String str2 = this.f185422m;
        if (!((com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).ya(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkRoomPopupNav", "dealWithMultiTalkroomClick multiTalkInfo is null!", null);
            tw4.e1.r(getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.h36), null);
            d();
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr2 = new Object[7];
            objArr2[0] = 4;
            objArr2[1] = Integer.valueOf(this.f185425p == bfVar ? 1 : 0);
            objArr2[2] = 0;
            objArr2[3] = 1;
            objArr2[4] = this.f185422m;
            objArr2[5] = Integer.valueOf(this.f185430u.field_roomId);
            objArr2[6] = Long.valueOf(this.f185430u.field_roomKey);
            g0Var2.c(13945, objArr2);
            return;
        }
        List listMa = ((com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).ma(str2);
        LinkedList linkedList = (LinkedList) listMa;
        if (linkedList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkRoomPopupNav", "dealWithMultiTalkroomClick multiTalkMemberList is empty!", null);
            tw4.e1.r(getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.h36), null);
            d();
            com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr3 = new Object[7];
            objArr3[0] = 4;
            objArr3[1] = Integer.valueOf(this.f185425p == bfVar ? 1 : 0);
            objArr3[2] = 0;
            objArr3[3] = 1;
            objArr3[4] = this.f185422m;
            objArr3[5] = Integer.valueOf(this.f185430u.field_roomId);
            objArr3[6] = Long.valueOf(this.f185430u.field_roomKey);
            g0Var3.c(13945, objArr3);
            return;
        }
        if (linkedList.size() == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomPopupNav", "just one now member now! wait for back service process!", null);
        }
        bf bfVar2 = this.f185425p;
        if (bfVar2 == bf.Talking) {
            Intent intent = new Intent();
            intent.putExtra("enterMainUiSource", 2);
            intent.putExtra("enterMainUiWxGroupId", str2);
            oq4.l.j(com.tencent.mm.sdk.platformtools.a3.f181960a, "multitalk", ".ui.MultiTalkMainUI", intent, null);
            com.tencent.mm.plugin.report.service.g0 g0Var4 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr4 = new Object[7];
            objArr4[0] = 4;
            objArr4[1] = Integer.valueOf(this.f185425p == bfVar ? 1 : 0);
            objArr4[2] = 0;
            objArr4[3] = 0;
            objArr4[4] = this.f185422m;
            objArr4[5] = Integer.valueOf(this.f185430u.field_roomId);
            objArr4[6] = Long.valueOf(this.f185430u.field_roomKey);
            g0Var4.c(13945, objArr4);
            return;
        }
        if (bfVar2 == bfVar) {
            com.tencent.mm.plugin.multitalk.model.y yVar = (com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class);
            String str3 = this.f185423n;
            ((com.tencent.mm.plugin.multitalk.model.d2) yVar).getClass();
            h83.c cVarG0 = com.tencent.mm.plugin.multitalk.model.e3.ya().G0(str2, str3);
            String str4 = cVarG0 != null ? cVarG0.field_inviteUserName : null;
            if (str4 != null) {
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                ((com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).getClass();
                ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                i16 = 1;
                g(context.getString(R.string.c0y, nt0.x1.c(str4)), b(listMa, this.f185423n), str2, linkedList.size(), 300L);
            } else {
                i16 = 1;
            }
            com.tencent.mm.plugin.report.service.g0 g0Var5 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr5 = new Object[7];
            objArr5[0] = 4;
            objArr5[i16] = Integer.valueOf(this.f185425p == bfVar ? i16 : 0);
            objArr5[2] = 0;
            objArr5[3] = 0;
            objArr5[4] = this.f185422m;
            objArr5[5] = Integer.valueOf(this.f185430u.field_roomId);
            objArr5[6] = Long.valueOf(this.f185430u.field_roomKey);
            g0Var5.c(13945, objArr5);
            return;
        }
        if (((com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).Ba()) {
            tw4.e1.r(getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.h1z), null);
            com.tencent.mm.plugin.report.service.g0 g0Var6 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr6 = new Object[7];
            objArr6[0] = 4;
            objArr6[1] = Integer.valueOf(this.f185425p == bfVar ? 1 : 0);
            objArr6[2] = 0;
            objArr6[3] = 1;
            objArr6[4] = this.f185422m;
            objArr6[5] = Integer.valueOf(this.f185430u.field_roomId);
            objArr6[6] = Long.valueOf(this.f185430u.field_roomKey);
            g0Var6.c(13945, objArr6);
            return;
        }
        if (linkedList.size() < r83.j.e()) {
            g(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.h3e), b(listMa, ""), str2, linkedList.size(), 300L);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13945, 4, 0, 0, 0, this.f185422m, Integer.valueOf(this.f185430u.field_roomId), Long.valueOf(this.f185430u.field_roomKey));
            return;
        }
        tw4.e1.r(getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.h26, r83.j.e() + ""), null);
        com.tencent.mm.plugin.report.service.g0 g0Var7 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr7 = new Object[7];
        objArr7[0] = 4;
        objArr7[1] = Integer.valueOf(this.f185425p == bfVar ? 1 : 0);
        objArr7[2] = 1;
        objArr7[3] = 1;
        objArr7[4] = this.f185422m;
        objArr7[5] = Integer.valueOf(this.f185430u.field_roomId);
        objArr7[6] = Long.valueOf(this.f185430u.field_roomKey);
        g0Var7.c(13945, objArr7);
    }

    public List b(List list, String str) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (str != null && str != "") {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str2 != null && !str2.equals(str)) {
                    arrayList2.add(str2);
                }
            }
            list = arrayList2;
        }
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            arrayList.add((String) it5.next());
        }
        return arrayList;
    }

    public void c() {
        LinearLayout linearLayout;
        af afVar = this.f185426q;
        if (afVar == null || (linearLayout = afVar.f185548a) == null || linearLayout.getVisibility() != 0) {
            return;
        }
        af.a(this.f185426q);
        this.f185426q.f185548a.setVisibility(8);
    }

    public void d() {
        setVisibility(8);
        af afVar = this.f185426q;
        if (afVar != null) {
            af.a(afVar);
        }
    }

    public final void e() {
        View.inflate(getContext(), getInitViewId(), this);
        this.f185431v = findViewById(R.id.m7p);
        this.f185432w = findViewById(R.id.aun);
        this.f185416d = (LinearLayout) findViewById(R.id.jws);
        this.f185419g = (TextView) findViewById(R.id.jx_);
        this.f185420h = (TextView) findViewById(R.id.jxa);
        this.f185421i = (TextView) findViewById(R.id.jxb);
        this.f185427r = (LinearLayout) findViewById(R.id.jwg);
        this.f185428s = (LinearLayout) findViewById(R.id.jwf);
        this.f185429t = (LinearLayout) findViewById(R.id.jwe);
        this.f185417e = (WeImageView) findViewById(R.id.a4f);
        this.f185418f = findViewById(R.id.k55);
        this.f185416d.setOnClickListener(new ve(this));
        ((WindowManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("window")).getDefaultDisplay().getMetrics(new DisplayMetrics());
        this.A = (int) Math.floor((r0.widthPixels - lk.a(getContext(), 56)) / lk.a(getContext(), 48));
    }

    public boolean f(int i16) {
        return true;
    }

    public void g(String str, List list, String str2, int i16, long j16) throws Resources.NotFoundException {
        setNavBackgroundColor(0);
        this.f185417e.setVisibility(4);
        af afVar = new af(this, this.f185425p == bf.Inviting, null);
        this.f185426q = afVar;
        we weVar = new we(this, str2);
        xe xeVar = new xe(this, str2);
        afVar.f185550c.setText(str);
        this.f185427r.setVisibility(0);
        this.f185427r.removeAllViews();
        if (list != null) {
            if (list.size() > this.A) {
                this.f185428s.setVisibility(0);
                this.f185428s.removeAllViews();
            }
            if (list.size() > this.A * 2) {
                this.f185429t.setVisibility(0);
                this.f185429t.removeAllViews();
            }
        }
        Iterator it = list.iterator();
        int i17 = 0;
        while (it.hasNext()) {
            String str3 = (String) it.next();
            ImageView imageView = new ImageView(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 40), is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 40));
            layoutParams.rightMargin = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setLayoutParams(layoutParams);
            int i18 = this.A;
            if (i17 < i18) {
                this.f185427r.addView(imageView);
            } else if (i17 >= i18 && i17 < i18 * 2) {
                this.f185428s.addView(imageView);
            } else if (i17 >= i18 * 2 && i17 < i18 * 3) {
                this.f185429t.addView(imageView);
            }
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, str3);
            i17++;
        }
        ((Button) findViewById(R.id.jvy)).setOnClickListener(weVar);
        afVar.f185549b.setOnClickListener(xeVar);
        View view = this.f185433x;
        if (view != null) {
            view.setOnClickListener(xeVar);
        }
        LinearLayout linearLayout = afVar.f185548a;
        if (linearLayout.getVisibility() != 0) {
            linearLayout.setVisibility(0);
            j(linearLayout, j16);
            i(true);
            View view2 = this.f185433x;
            if (view2 != null) {
                view2.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.bc));
            }
        }
    }

    public int getInitViewId() {
        return R.layout.c3g;
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(boolean r13) {
        /*
            Method dump skipped, instructions count: 672
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.MultiTalkRoomPopupNav.h(boolean):void");
    }

    public final void i(boolean z16) {
        View view = this.f185433x;
        if (view != null) {
            if (!z16) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/MultiTalkRoomPopupNav", "showRootTipsBarBg", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/MultiTalkRoomPopupNav", "showRootTipsBarBg", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = this.f185432w;
                if (view2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/MultiTalkRoomPopupNav", "showRootTipsBarBg", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/ui/MultiTalkRoomPopupNav", "showRootTipsBarBg", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                setNavBackgroundResource(R.drawable.b7a);
                WeImageView weImageView = this.f185417e;
                if (weImageView != null) {
                    weImageView.setVisibility(0);
                    return;
                }
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/ui/MultiTalkRoomPopupNav", "showRootTipsBarBg", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/MultiTalkRoomPopupNav", "showRootTipsBarBg", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f185432w;
            if (view3 != null) {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/ui/MultiTalkRoomPopupNav", "showRootTipsBarBg", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/ui/MultiTalkRoomPopupNav", "showRootTipsBarBg", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            setNavBackgroundColor(0);
            WeImageView weImageView2 = this.f185417e;
            if (weImageView2 != null) {
                weImageView2.setVisibility(4);
            }
            nx4.c cVar = this.f185434y;
            if (cVar != null) {
                cVar.w();
            }
        }
    }

    public void j(LinearLayout linearLayout, long j16) throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.dc);
        animationLoadAnimation.setDuration(j16);
        linearLayout.startAnimation(animationLoadAnimation);
    }

    public void k(LinearLayout linearLayout, long j16) throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.dg);
        animationLoadAnimation.setAnimationListener(new ye(this, linearLayout));
        linearLayout.startAnimation(animationLoadAnimation);
    }

    public void setChattingContext(nx4.c cVar) {
        this.f185434y = cVar;
    }

    public void setCurrentSenderUserName(String str) {
        this.f185423n = str;
    }

    public void setEnterMultiTalkListener(ze zeVar) {
        this.f185435z = zeVar;
    }

    public void setGroupUserName(String str) {
        this.f185422m = str;
    }

    public void setInChatRoom(boolean z16) {
        this.f185424o = z16;
    }

    public void setMultiTalkInfo(gl.y7 y7Var) {
        this.f185430u = y7Var;
    }

    public void setNavBackgroundColor(int i16) {
        LinearLayout linearLayout = this.f185416d;
        if (linearLayout != null) {
            linearLayout.setBackgroundColor(i16);
        }
    }

    public void setNavBackgroundResource(int i16) {
        LinearLayout linearLayout = this.f185416d;
        if (linearLayout != null) {
            linearLayout.setBackgroundResource(i16);
        }
    }

    public void setRootTipsBarBackground(View view) {
        this.f185433x = view;
    }

    public void setUserTalkingStatus(bf bfVar) {
        this.f185425p = bfVar;
    }

    public MultiTalkRoomPopupNav(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185425p = bf.NotInTalking;
        this.f185430u = new wv0.j();
        e();
    }
}
