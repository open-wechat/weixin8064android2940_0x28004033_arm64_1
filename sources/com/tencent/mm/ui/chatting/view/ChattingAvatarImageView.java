package com.tencent.mm.ui.chatting.view;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.PatTipNeedDismissEvent;
import com.tencent.mm.plugin.patmsg.ui.AvatarPatTipImageView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;

/* loaded from: classes7.dex */
public class ChattingAvatarImageView extends AvatarPatTipImageView {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f190272p = 0;

    /* renamed from: m, reason: collision with root package name */
    public final IListener f190273m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f190274n;

    /* renamed from: o, reason: collision with root package name */
    public final Runnable f190275o;

    public ChattingAvatarImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.plugin.patmsg.ui.AvatarPatTipImageView
    public float getTipTextSize() {
        try {
            return ((TextView) this.f144093i.getContentView().findViewById(R.id.kpx)).getTextSize();
        } catch (Throwable th6) {
            m2.n("MicroMsg.ChattingAvatarImageView", th6, "getTipTextSize err", new Object[0]);
            return 0.0f;
        }
    }

    @Override // com.tencent.mm.plugin.patmsg.ui.AvatarPatTipImageView, de3.m
    public void m(CharSequence charSequence) {
        View contentView = this.f144093i.getContentView();
        TextView textView = (TextView) contentView.findViewById(R.id.kpx);
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        Context context = a3.f181960a;
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, charSequence));
        oj.p0(textView.getPaint());
        TextView textView2 = (TextView) contentView.findViewById(R.id.f42604qn1);
        oj.p0(textView2.getPaint());
        textView2.setOnClickListener(new d(this));
        postDelayed(this.f190275o, 200L);
    }

    @Override // com.tencent.mm.plugin.patmsg.ui.AvatarPatTipImageView, com.tencent.mm.plugin.patmsg.ui.AvatarPatImageView, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f190275o);
        this.f190273m.dead();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.f42603qn0, a3.f181960a.getString(R.string.f48496hg2)));
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i16) {
        super.onVisibilityChanged(view, i16);
        IListener iListener = this.f190273m;
        if (iListener != null) {
            if (i16 == 8) {
                iListener.dead();
            } else if (i16 == 0) {
                iListener.alive();
            }
        }
    }

    @Override // com.tencent.mm.plugin.patmsg.ui.AvatarPatTipImageView, android.view.View
    public void onWindowVisibilityChanged(int i16) {
        super.onWindowVisibilityChanged(i16);
        if (i16 == 8) {
            this.f144093i.dismiss();
            ((ge3.j) this.f144092h).a();
            ((ge3.j) this.f144092h).b();
        }
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i16, Bundle bundle) {
        ge3.b bVar;
        if (i16 == R.id.f42603qn0) {
            if (!(getDoubleClickListener() != null ? getDoubleClickListener().a(this) : false) && (bVar = this.f144092h) != null) {
                ((ge3.j) bVar).d();
            }
        }
        return super.performAccessibilityAction(i16, bundle);
    }

    public ChattingAvatarImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f190273m = new IListener<PatTipNeedDismissEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.ui.chatting.view.ChattingAvatarImageView.1
            {
                this.__eventId = 447918382;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i17 = ChattingAvatarImageView.f190272p;
                ChattingAvatarImageView chattingAvatarImageView = ChattingAvatarImageView.this;
                chattingAvatarImageView.f144093i.dismiss();
                ((ge3.j) chattingAvatarImageView.f144092h).a();
                ((ge3.j) chattingAvatarImageView.f144092h).b();
                if (!((PatTipNeedDismissEvent) iEvent).f51954g.f212434a) {
                    return false;
                }
                chattingAvatarImageView.f190273m.dead();
                return false;
            }
        };
        this.f190274n = false;
        this.f190275o = new c(this);
    }
}
