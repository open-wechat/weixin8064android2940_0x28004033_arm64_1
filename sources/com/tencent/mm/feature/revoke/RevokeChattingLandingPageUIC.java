package com.tencent.mm.feature.revoke;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.autogen.events.RevokeMsgEvent;
import com.tencent.mm.autogen.events.RevokeNativeMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.es;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import o80.c;
import o80.d;
import o80.e;
import o80.f;
import ob3.a;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.c0;
import wk5.n0;

/* loaded from: classes7.dex */
public final class RevokeChattingLandingPageUIC extends a {

    /* renamed from: p, reason: collision with root package name */
    public static final List f63843p = c0.i("img_gallery_msg_id", "Chat_Msg_Id", "app_msg_id");

    /* renamed from: q, reason: collision with root package name */
    public static final List f63844q = c0.i("img_gallery_talker", "Chat_User", "msg_talker", "key_group_solitatire_chatroom_username");

    /* renamed from: r, reason: collision with root package name */
    public static final List f63845r = c0.i("img_gallery_msg_svr_id", "serverMsgID");

    /* renamed from: d, reason: collision with root package name */
    public final g f63846d;

    /* renamed from: e, reason: collision with root package name */
    public final g f63847e;

    /* renamed from: f, reason: collision with root package name */
    public final g f63848f;

    /* renamed from: g, reason: collision with root package name */
    public final g f63849g;

    /* renamed from: h, reason: collision with root package name */
    public final IListener f63850h;

    /* renamed from: i, reason: collision with root package name */
    public final IListener f63851i;

    /* renamed from: m, reason: collision with root package name */
    public final g f63852m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f63853n;

    /* renamed from: o, reason: collision with root package name */
    public final c f63854o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevokeChattingLandingPageUIC(final AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f63846d = h.a(new f(this));
        this.f63847e = h.a(new o80.h(this));
        this.f63848f = h.a(new o80.g(this));
        this.f63849g = h.a(new e(this));
        this.f63850h = new IListener<RevokeMsgEvent>(activity) { // from class: com.tencent.mm.feature.revoke.RevokeChattingLandingPageUIC$revokeReceiveMessageListener$1
            {
                this.__eventId = 675629679;
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0081  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r12) {
                /*
                    r11 = this;
                    com.tencent.mm.autogen.events.RevokeMsgEvent r12 = (com.tencent.mm.autogen.events.RevokeMsgEvent) r12
                    java.lang.String r0 = "event"
                    kotlin.jvm.internal.o.g(r12, r0)
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "RevokeMsgEvent called with: eventMsgId:"
                    r0.<init>(r1)
                    dl.ds r12 = r12.f52060g
                    long r1 = r12.f212649a
                    r0.append(r1)
                    java.lang.String r1 = " openMsgId:"
                    r0.append(r1)
                    com.tencent.mm.feature.revoke.RevokeChattingLandingPageUIC r1 = r2
                    long r2 = r1.J3()
                    r0.append(r2)
                    java.lang.String r2 = " eventMsgSrvId:"
                    r0.append(r2)
                    long r2 = r12.f212653e
                    r0.append(r2)
                    java.lang.String r2 = " openMsgSrvId:"
                    r0.append(r2)
                    oh5.g r2 = r1.f63848f
                    r3 = r2
                    oh5.n r3 = (oh5.n) r3
                    java.lang.Object r3 = r3.getValue()
                    java.lang.Number r3 = (java.lang.Number) r3
                    long r3 = r3.longValue()
                    r0.append(r3)
                    java.lang.String r0 = r0.toString()
                    r3 = 0
                    java.lang.String r4 = "MRevokeChat.LandingPageUIC"
                    com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r3)
                    long r3 = r12.f212649a
                    long r5 = r1.J3()
                    r7 = 0
                    int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                    r9 = 1
                    r10 = 0
                    if (r0 != 0) goto L5d
                    goto L63
                L5d:
                    int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                    if (r0 != 0) goto L63
                    r0 = r9
                    goto L64
                L63:
                    r0 = r10
                L64:
                    if (r0 != 0) goto L81
                    long r3 = r12.f212653e
                    oh5.n r2 = (oh5.n) r2
                    java.lang.Object r12 = r2.getValue()
                    java.lang.Number r12 = (java.lang.Number) r12
                    long r5 = r12.longValue()
                    int r12 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                    if (r12 != 0) goto L79
                    goto L7e
                L79:
                    int r12 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                    if (r12 != 0) goto L7e
                    goto L7f
                L7e:
                    r9 = r10
                L7f:
                    if (r9 == 0) goto L84
                L81:
                    r1.K3()
                L84:
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.revoke.RevokeChattingLandingPageUIC$revokeReceiveMessageListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f63851i = new IListener<RevokeNativeMsgEvent>(activity) { // from class: com.tencent.mm.feature.revoke.RevokeChattingLandingPageUIC$mRevokeNativeMessageListener$1
            {
                this.__eventId = 690552614;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RevokeNativeMsgEvent event = (RevokeNativeMsgEvent) iEvent;
                o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("RevokeNativeMsgEvent called with: eventMsgId:");
                es esVar = event.f52061g;
                sb6.append(esVar.f212741a);
                sb6.append(" openMsgId:");
                RevokeChattingLandingPageUIC revokeChattingLandingPageUIC = this;
                sb6.append(revokeChattingLandingPageUIC.J3());
                sb6.append(' ');
                m2.j("MRevokeChat.LandingPageUIC", sb6.toString(), null);
                long j16 = esVar.f212741a;
                long jJ3 = revokeChattingLandingPageUIC.J3();
                if (jJ3 != 0 && j16 == jJ3) {
                    revokeChattingLandingPageUIC.K3();
                }
                return false;
            }
        };
        this.f63852m = h.a(new d(this, activity));
        this.f63854o = new c(new WeakReference(this));
    }

    public final long I3(String preValueKey, List keyList) {
        o.g(preValueKey, "preValueKey");
        o.g(keyList, "keyList");
        long longExtra = getIntent().getLongExtra(preValueKey, 0L);
        if (longExtra != 0) {
            return longExtra;
        }
        Iterator it = keyList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Bundle extras = getIntent().getExtras();
            Object obj = extras != null ? extras.get(str) : null;
            long jLongValue = obj instanceof Long ? ((Number) obj).longValue() : (!(obj instanceof String) || n0.K((CharSequence) obj)) ? 0L : x8.E1((String) obj);
            if (jLongValue != 0) {
                return jLongValue;
            }
        }
        return 0L;
    }

    public final long J3() {
        return ((Number) ((n) this.f63846d).getValue()).longValue();
    }

    public final void K3() {
        if (AppUIForegroundOwner.INSTANCE.isForeground()) {
            ((n) this.f63852m).getValue();
        } else {
            this.f63853n = true;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f63850h.alive();
        this.f63851i.alive();
        AppUIForegroundOwner.INSTANCE.addLifecycleCallback(this.f63854o);
        m2.j("MRevokeChat.LandingPageUIC", "onCreate() openMsgId:" + J3() + " openMsgSrvId:" + ((Number) ((n) this.f63848f).getValue()).longValue() + " act:" + getActivity().getClass().getSimpleName(), null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        AppUIForegroundOwner.INSTANCE.removeLifecycleCallback(this.f63854o);
        m2.j("MRevokeChat.LandingPageUIC", "onDestroy()", null);
    }
}
