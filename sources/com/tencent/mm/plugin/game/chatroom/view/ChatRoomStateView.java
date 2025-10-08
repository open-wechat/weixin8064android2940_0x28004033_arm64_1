package com.tencent.mm.plugin.game.chatroom.view;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.Color;
import com.tencent.mm.plugin.game.autogen.chatroom.Notification;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes9.dex */
public class ChatRoomStateView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public Context f130517d;

    /* renamed from: e, reason: collision with root package name */
    public View f130518e;

    /* renamed from: f, reason: collision with root package name */
    public ChatMemberListView f130519f;

    /* renamed from: g, reason: collision with root package name */
    public View f130520g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f130521h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f130522i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f130523m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f130524n;

    /* renamed from: o, reason: collision with root package name */
    public String f130525o;

    /* renamed from: p, reason: collision with root package name */
    public final List f130526p;

    /* renamed from: q, reason: collision with root package name */
    public Notification f130527q;

    /* renamed from: r, reason: collision with root package name */
    public String f130528r;

    /* renamed from: s, reason: collision with root package name */
    public final e4 f130529s;

    /* renamed from: t, reason: collision with root package name */
    public final e4 f130530t;

    public ChatRoomStateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f130526p = new CopyOnWriteArrayList();
        this.f130529s = new e4(new o0(this), false);
        this.f130530t = new e4(new p0(this), false);
        this.f130517d = context;
        LayoutInflater.from(context).inflate(R.layout.f44494s2, this);
        this.f130519f = (ChatMemberListView) findViewById(R.id.bgb);
    }

    public final void a() {
        if (x8.K0(this.f130528r)) {
            return;
        }
        this.f130524n.setTextColor(this.f130517d.getResources().getColor(R.color.BW_100_Alpha_0_5));
        this.f130524n.setText(this.f130528r);
        this.f130524n.setVisibility(0);
        this.f130524n.setTag(1);
    }

    public final void b(Notification notification) {
        if (this.f130518e == null || notification == null) {
            return;
        }
        this.f130527q = notification;
        View view = this.f130520g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/ChatRoomStateView", "showNotification", "(Lcom/tencent/mm/plugin/game/autogen/chatroom/Notification;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomStateView", "showNotification", "(Lcom/tencent/mm/plugin/game/autogen/chatroom/Notification;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f130520g.setClickable(false);
        if (notification.jump_info != null) {
            this.f130520g.setClickable(true);
            this.f130520g.setOnClickListener(new q0(this, notification));
        }
        Color color = notification.background_color;
        if (color != null) {
            String str = color.dark_color;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            Integer numL = bu2.y.l(str);
            if (numL != null) {
                ((GradientDrawable) this.f130520g.getBackground()).setColor(numL.intValue());
            }
        }
        if (x8.K0(notification.left_icon_url)) {
            this.f130521h.setVisibility(8);
        } else {
            this.f130521h.setVisibility(0);
            if (!(this.f130521h.getTag() instanceof String) || !this.f130521h.getTag().equals(notification.left_icon_url)) {
                this.f130521h.setTag(notification.left_icon_url);
                aw2.y.a().e(this.f130521h, notification.left_icon_url, null, null);
            }
        }
        this.f130522i.setText(notification.wording);
        Color color2 = notification.word_color;
        if (color2 != null) {
            String str2 = color2.dark_color;
            Integer numL2 = bu2.y.l(str2 != null ? str2 : "");
            if (numL2 != null) {
                this.f130522i.setTextColor(numL2.intValue());
            }
        }
        if (x8.K0(notification.right_icon_url)) {
            this.f130523m.setVisibility(8);
            return;
        }
        this.f130523m.setVisibility(0);
        if (!(this.f130523m.getTag() instanceof String) || !this.f130523m.getTag().equals(notification.right_icon_url)) {
            this.f130523m.setTag(notification.right_icon_url);
            aw2.y.a().e(this.f130523m, notification.right_icon_url, null, null);
        }
        this.f130523m.setClickable(false);
        if (notification.right_icon_can_close) {
            this.f130523m.setClickable(true);
            this.f130523m.setOnClickListener(new r0(this, notification));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e4 e4Var = this.f130529s;
        if (e4Var != null) {
            e4Var.d();
        }
        e4 e4Var2 = this.f130530t;
        if (e4Var2 != null) {
            e4Var2.d();
        }
    }

    public void setPremadeCardInfo(String str) {
        this.f130519f.setPremadeCardInfo(str);
    }

    public void setStateChangeListener(du2.l lVar) {
        this.f130519f.setStateChangeListener(lVar);
    }

    public ChatRoomStateView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f130526p = new CopyOnWriteArrayList();
        this.f130529s = new e4(new o0(this), false);
        this.f130530t = new e4(new p0(this), false);
        this.f130517d = context;
        LayoutInflater.from(context).inflate(R.layout.f44494s2, this);
        this.f130519f = (ChatMemberListView) findViewById(R.id.bgb);
    }
}
