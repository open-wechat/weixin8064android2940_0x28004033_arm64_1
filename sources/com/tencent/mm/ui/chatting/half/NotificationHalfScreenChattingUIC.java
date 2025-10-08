package com.tencent.mm.ui.chatting.half;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.SendMsgSuccessEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.component.tb;
import com.tencent.mm.ui.ub;
import cy4.c0;
import cy4.y;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import kq1.a;
import lq1.v;
import nx4.c;
import pz4.h0;
import wy4.m;
import wy4.n;

/* loaded from: classes7.dex */
public final class NotificationHalfScreenChattingUIC extends y {
    public static final /* synthetic */ int K = 0;
    public String F;
    public String G;
    public long H;
    public boolean I;

    /* renamed from: J */
    public final IListener f189593J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationHalfScreenChattingUIC(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.F = "";
        this.G = "";
        final b0 b0Var = b0.f50648d;
        this.f189593J = new IListener<SendMsgSuccessEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.half.NotificationHalfScreenChattingUIC$msgSuccessListener$1
            {
                this.__eventId = -1168836192;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SendMsgSuccessEvent event = (SendMsgSuccessEvent) iEvent;
                o.g(event, "event");
                i8 i8Var = event.f52097g.f213874a;
                if (i8Var.J0() == 1) {
                    String strV0 = i8Var.V0();
                    NotificationHalfScreenChattingUIC notificationHalfScreenChattingUIC = this.f189594d;
                    if (strV0.equals(notificationHalfScreenChattingUIC.F)) {
                        notificationHalfScreenChattingUIC.o4(m.f418185e);
                    }
                }
                return true;
            }
        };
    }

    @Override // com.tencent.mm.ui.chatting.ia
    public void P3() {
    }

    @Override // cy4.y, com.tencent.mm.ui.chatting.ia
    public boolean V3(tb headerComponent, c chattingContext) {
        o.g(headerComponent, "headerComponent");
        o.g(chattingContext, "chattingContext");
        if (m4()) {
            return false;
        }
        n4(headerComponent, chattingContext);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.ia
    public void b4() {
        if (getActivity().isFinishing() || getActivity().isDestroyed()) {
            return;
        }
        getActivity().finish();
    }

    @Override // com.tencent.mm.ui.chatting.ia
    public void d4() {
        o4(m.f418187g);
        this.I = true;
    }

    @Override // cy4.y
    public void g4() {
        getIntent().putExtra("finish_direct", false);
        super.g4();
    }

    @Override // cy4.y
    public float h4() {
        return 0.75f;
    }

    @Override // cy4.y
    public int i4() {
        return 1;
    }

    @Override // cy4.y
    public ub j4() {
        return new c0(this);
    }

    @Override // cy4.y
    public void k4(tb headerComponent, ub optionListener, c chattingContext) {
        o.g(headerComponent, "headerComponent");
        o.g(optionListener, "optionListener");
        o.g(chattingContext, "chattingContext");
        headerComponent.G0(0, 0, R.raw.sign_unread_regular, optionListener);
        chattingContext.f315264l.showOptionMenu(0, true);
    }

    @Override // cy4.y
    public boolean l4() {
        return !getIntent().getBooleanExtra("KIsEnterFromHalfScreen", false);
    }

    public final void o4(m actionType) {
        if (m4() || this.I) {
            m2.j("MicroMsg.NotificationHalfScreenChattingUIC", "reportHalfScreenAction expanded or marked as unread, ignore", null);
            return;
        }
        n nVar = n.f418191a;
        String talker = this.F;
        long j16 = this.H;
        String baseActivityClassName = this.G;
        o.g(actionType, "actionType");
        o.g(talker, "talker");
        o.g(baseActivityClassName, "baseActivityClassName");
        Map map = n.f418192b;
        ((LinkedHashMap) map).clear();
        map.put("chat_name", talker);
        map.put("select_the_click", Integer.valueOf(actionType.f418190d));
        map.put("push_reception_time", Long.valueOf(j16));
        map.put("push_pop_up_scene", Integer.valueOf(nVar.a(baseActivityClassName)));
        m2.j("MicroMsg.NotificationHalfScreenReporter", "reportHalfScreenAction: " + map, null);
        v vVar = (v) n0.c(v.class);
        if (vVar != null) {
            ((a) vVar).lc("msg_half_screen_act_event", map, 35045);
        }
    }

    @Override // cy4.y, com.tencent.mm.ui.chatting.ia, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        String stringExtra = getIntent().getStringExtra("Main_User");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.F = stringExtra;
        this.H = getIntent().getLongExtra("notification_create_time", 0L);
        String stringExtra2 = getIntent().getStringExtra("notification_task_base_activity_name");
        this.G = stringExtra2 != null ? stringExtra2 : "";
        m2.j("MicroMsg.NotificationHalfScreenChattingUIC", "initReportData talker: " + this.F + ", baseActivityClassName: " + this.G + ", notificationCreateTime: " + this.H, null);
        this.f189593J.alive();
    }

    @Override // cy4.y, com.tencent.mm.ui.chatting.ia, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        Activity activity;
        super.onCreateBefore(bundle);
        AppCompatActivity newActivity = getActivity();
        String stringExtra = getIntent().getStringExtra("key_current_task_affinity");
        if (stringExtra == null) {
            stringExtra = "";
        }
        o.g(newActivity, "newActivity");
        StringBuilder sb6 = new StringBuilder("updateHalfScreenActivity: newActivity = ");
        sb6.append(newActivity);
        sb6.append(" oldActivity = ");
        WeakReference weakReference = h0.f331979a;
        sb6.append(weakReference != null ? (Activity) weakReference.get() : null);
        sb6.append(" taskAffinity = ");
        sb6.append(stringExtra);
        m2.j("MicroMsg.NotificationHalfScreenHelper", sb6.toString(), null);
        WeakReference weakReference2 = h0.f331979a;
        if (weakReference2 != null && (activity = (Activity) weakReference2.get()) != null && !activity.isFinishing() && !o.b(h0.f331980b, stringExtra)) {
            activity.finish();
        }
        h0.f331980b = stringExtra;
        h0.f331979a = new WeakReference(newActivity);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onPreDestroyed() {
        super.onPreDestroyed();
        o4(m.f418186f);
        this.f189593J.dead();
    }
}
