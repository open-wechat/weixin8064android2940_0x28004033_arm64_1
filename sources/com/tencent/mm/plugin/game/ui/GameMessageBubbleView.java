package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.ui.chat_tab.ChatRoomTabUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class GameMessageBubbleView extends LinearLayout implements View.OnClickListener, r75.a0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f132488d;

    /* renamed from: e, reason: collision with root package name */
    public View f132489e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f132490f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f132491g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.plugin.game.model.e1 f132492h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f132493i;

    /* renamed from: m, reason: collision with root package name */
    public long f132494m;

    public GameMessageBubbleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f132493i = false;
        this.f132494m = 0L;
        this.f132488d = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005b, code lost:
    
        if (r0.Z1.containsKey(r0.Y1.f131968c) == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            r5 = this;
            java.lang.Class<vt2.r1> r0 = vt2.r1.class
            bv4.m r0 = bv4.n0.c(r0)
            vt2.r1 r0 = (vt2.r1) r0
            com.tencent.mm.plugin.game.m1 r0 = (com.tencent.mm.plugin.game.m1) r0
            com.tencent.mm.plugin.game.model.i1 r0 = r0.da()
            com.tencent.mm.plugin.game.model.e1 r0 = r0.i()
            r5.f132492h = r0
            r1 = 8
            r2 = 0
            if (r0 != 0) goto L22
            android.view.View r0 = r5.f132489e
            r0.setOnClickListener(r2)
            r5.setVisibility(r1)
            goto L90
        L22:
            r0.y0()
            com.tencent.mm.plugin.game.model.e1 r0 = r5.f132492h
            int r3 = r0.field_msgType
            r4 = 100
            if (r3 != r4) goto L6d
            com.tencent.mm.plugin.game.model.p0 r0 = r0.Y1
            java.lang.String r0 = r0.f131967b
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto L5d
            com.tencent.mm.plugin.game.model.e1 r0 = r5.f132492h
            com.tencent.mm.plugin.game.model.p0 r0 = r0.Y1
            java.lang.String r0 = r0.f131966a
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto L5d
            com.tencent.mm.plugin.game.model.e1 r0 = r5.f132492h
            com.tencent.mm.plugin.game.model.p0 r0 = r0.Y1
            java.lang.String r0 = r0.f131968c
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto L5d
            com.tencent.mm.plugin.game.model.e1 r0 = r5.f132492h
            java.util.HashMap r3 = r0.Z1
            com.tencent.mm.plugin.game.model.p0 r0 = r0.Y1
            java.lang.String r0 = r0.f131968c
            boolean r0 = r3.containsKey(r0)
            if (r0 != 0) goto L6d
        L5d:
            java.lang.String r0 = "MicroMsg.GameMessageHeaderView"
            java.lang.String r3 = "bubble is invalid"
            com.tencent.mm.sdk.platformtools.m2.s(r0, r3, r2)
            android.view.View r0 = r5.f132489e
            r0.setOnClickListener(r2)
            r5.setVisibility(r1)
            return
        L6d:
            android.widget.TextView r0 = r5.f132490f
            com.tencent.mm.plugin.game.model.e1 r1 = r5.f132492h
            com.tencent.mm.plugin.game.model.p0 r1 = r1.Y1
            java.lang.String r1 = r1.f131967b
            r0.setText(r1)
            vu0.a r0 = vu0.a.b()
            com.tencent.mm.plugin.game.model.e1 r1 = r5.f132492h
            com.tencent.mm.plugin.game.model.p0 r1 = r1.Y1
            java.lang.String r1 = r1.f131966a
            android.widget.ImageView r2 = r5.f132491g
            r0.g(r1, r2)
            android.view.View r0 = r5.f132489e
            r0.setOnClickListener(r5)
            r0 = 0
            r5.setVisibility(r0)
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.ui.GameMessageBubbleView.a():void");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        int iV;
        int i17;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameMessageBubbleView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (System.currentTimeMillis() - this.f132494m <= 500) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameMessageBubbleView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (this.f132492h == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameMessageBubbleView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().e();
        com.tencent.mm.plugin.game.model.e1 e1Var = this.f132492h;
        int i18 = e1Var.field_msgType;
        Context context = this.f132488d;
        if (i18 == 100) {
            if (x8.K0(e1Var.Y1.f131968c)) {
                this.f132494m = System.currentTimeMillis();
            } else {
                com.tencent.mm.plugin.game.model.e1 e1Var2 = this.f132492h;
                com.tencent.mm.plugin.game.model.r0 r0Var = (com.tencent.mm.plugin.game.model.r0) e1Var2.Z1.get(e1Var2.Y1.f131968c);
                if (r0Var != null) {
                    com.tencent.mm.plugin.game.model.e1 e1Var3 = this.f132492h;
                    int iA = com.tencent.mm.plugin.game.model.g1.a(context, e1Var3, r0Var, e1Var3.field_appId, 1007);
                    if (iA != 0) {
                        Context context2 = this.f132488d;
                        com.tencent.mm.plugin.game.model.e1 e1Var4 = this.f132492h;
                        com.tencent.mm.game.report.l.d(context2, 10, 1007, 1, iA, 0, e1Var4.field_appId, 0, e1Var4.L2, e1Var4.field_gameMsgId, e1Var4.M2, com.tencent.mm.game.report.l.a(null, null, e1Var4.N2, null));
                    }
                    if (r0Var.f131992d != 4) {
                        this.f132492h.field_isRead = true;
                        ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().update(this.f132492h, new String[0]);
                    }
                }
                this.f132494m = System.currentTimeMillis();
            }
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameMessageBubbleView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (e1Var != null && e1Var.f131843b2 != 3) {
            e1Var.field_isRead = true;
            ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().update(this.f132492h, new String[0]);
        }
        com.tencent.mm.plugin.game.model.e1 e1Var5 = this.f132492h;
        int i19 = e1Var5.f131843b2;
        if (i19 != 1) {
            if (i19 != 2) {
                if (i19 != 3) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameMessageHeaderView", "unknown bubble_action = " + this.f132492h.f131843b2, null);
                    ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameMessageBubbleView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                Intent intent = new Intent();
                if (((ud0.i) ((ud0.l) bv4.n0.c(ud0.l.class))).aa(iw1.d0.clicfg_game_open_message_center_v2, 1) == 1) {
                    intent.setClass(context, ChatRoomTabUI.class);
                } else {
                    intent.setClass(context, GameMessageUI.class);
                }
                intent.putExtra("game_report_from_scene", 1007);
                Context context3 = this.f132488d;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(context3, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/GameMessageBubbleView", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context3.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context3, "com/tencent/mm/plugin/game/ui/GameMessageBubbleView", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                iV = 6;
            } else if (x8.K0(e1Var5.field_appId)) {
                i16 = 0;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameMessageHeaderView", "message type : " + this.f132492h.field_msgType + " ,message.field_appId is null.", null);
                i17 = i16;
            } else {
                Bundle bundle = new Bundle();
                bundle.putCharSequence("game_app_id", this.f132492h.field_appId);
                bundle.putInt("game_report_from_scene", 1007);
                iV = aw2.f.o(context, this.f132492h.field_appId, null, bundle, 0);
            }
            i17 = iV;
        } else {
            i16 = 0;
            String str = e1Var5.P1;
            if (!x8.K0(str)) {
                iV = aw2.f.v(context, str, "game_center_bubble", null);
                i17 = iV;
            }
            i17 = i16;
        }
        Context context4 = this.f132488d;
        com.tencent.mm.plugin.game.model.e1 e1Var6 = this.f132492h;
        com.tencent.mm.game.report.l.d(context4, 10, 1007, 1, i17, 0, e1Var6.field_appId, 0, e1Var6.field_msgType, e1Var6.field_gameMsgId, e1Var6.M2, com.tencent.mm.game.report.l.a(null, null, e1Var6.N2, null));
        this.f132494m = System.currentTimeMillis();
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameMessageBubbleView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        if (this.f132493i) {
            return;
        }
        this.f132491g = (ImageView) findViewById(R.id.gnj);
        this.f132490f = (TextView) findViewById(R.id.gni);
        this.f132489e = findViewById(R.id.gnk);
        setVisibility(8);
        this.f132493i = true;
    }
}
