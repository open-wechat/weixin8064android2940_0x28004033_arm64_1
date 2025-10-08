package com.tencent.mm.plugin.game.ui.message;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.tencent.mm.autogen.events.GameMessageStorageNotifyEvent;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView;
import com.tencent.mm.pluginsdk.event.IListenerMStorage;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;

/* loaded from: classes9.dex */
public class InteractiveMsgMRecycleView extends MRecyclerView {
    public Context Y1;
    public int Z1;

    /* renamed from: a2 */
    public f0 f133053a2;

    /* renamed from: b2 */
    public rj.j f133054b2;

    /* renamed from: c2 */
    public j1 f133055c2;

    /* renamed from: d2 */
    public boolean f133056d2;

    /* renamed from: e2 */
    public String f133057e2;

    /* renamed from: f2 */
    public Runnable f133058f2;

    /* renamed from: g2 */
    public boolean f133059g2;

    /* renamed from: h2 */
    public Handler f133060h2;

    /* renamed from: i2 */
    public LinkedList f133061i2;

    /* renamed from: j2 */
    public final Set f133062j2;

    /* renamed from: k2 */
    public final IListenerMStorage f133063k2;

    /* renamed from: com.tencent.mm.plugin.game.ui.message.InteractiveMsgMRecycleView$4 */
    public class AnonymousClass4 extends IListenerMStorage {
        public AnonymousClass4() {
        }

        @Override // com.tencent.mm.pluginsdk.event.IListenerMStorage
        public void d(IEvent iEvent) {
            if (iEvent instanceof GameMessageStorageNotifyEvent) {
                InteractiveMsgMRecycleView interactiveMsgMRecycleView = InteractiveMsgMRecycleView.this;
                interactiveMsgMRecycleView.getClass();
                ((rd5.t0) rd5.t0.f344539d).g(new v(interactiveMsgMRecycleView));
            }
        }
    }

    public InteractiveMsgMRecycleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f133061i2 = new LinkedList();
        this.f133062j2 = new HashSet();
        this.f133063k2 = new IListenerMStorage() { // from class: com.tencent.mm.plugin.game.ui.message.InteractiveMsgMRecycleView.4
            public AnonymousClass4() {
            }

            @Override // com.tencent.mm.pluginsdk.event.IListenerMStorage
            public void d(IEvent iEvent) {
                if (iEvent instanceof GameMessageStorageNotifyEvent) {
                    InteractiveMsgMRecycleView interactiveMsgMRecycleView = InteractiveMsgMRecycleView.this;
                    interactiveMsgMRecycleView.getClass();
                    ((rd5.t0) rd5.t0.f344539d).g(new v(interactiveMsgMRecycleView));
                }
            }
        };
    }

    public static void j1(InteractiveMsgMRecycleView interactiveMsgMRecycleView, String str, boolean z16, int i16) {
        interactiveMsgMRecycleView.getClass();
        ((rd5.t0) rd5.t0.f344539d).h(new z(interactiveMsgMRecycleView, str, z16, i16), "InteractiveMsg");
    }

    public static void k1(InteractiveMsgMRecycleView interactiveMsgMRecycleView, ImageView imageView, String str, float f16) {
        if (!((on0.f) interactiveMsgMRecycleView.f133054b2).k(str)) {
            interactiveMsgMRecycleView.p1(imageView, str, f16);
            return;
        }
        Bitmap bitmap = (Bitmap) ((mn0.h) interactiveMsgMRecycleView.f133054b2).get(str);
        if (bitmap == null || bitmap.isRecycled()) {
            interactiveMsgMRecycleView.p1(imageView, str, f16);
        } else {
            imageView.setImageBitmap(bitmap);
        }
    }

    public static void l1(InteractiveMsgMRecycleView interactiveMsgMRecycleView, ImageView imageView, String str) {
        if (!((on0.f) interactiveMsgMRecycleView.f133054b2).k(str)) {
            interactiveMsgMRecycleView.p1(imageView, str, 0.0f);
            return;
        }
        Bitmap bitmap = (Bitmap) ((mn0.h) interactiveMsgMRecycleView.f133054b2).get(str);
        if (bitmap == null || bitmap.isRecycled()) {
            interactiveMsgMRecycleView.p1(imageView, str, 0.0f);
        } else {
            imageView.setImageBitmap(bitmap);
        }
    }

    public static void n1(InteractiveMsgMRecycleView interactiveMsgMRecycleView, String str, int i16, String str2, int i17, int i18) {
        interactiveMsgMRecycleView.getClass();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        yt2.z zVar = new yt2.z();
        yt2.y yVar = new yt2.y();
        yVar.f439506d = str;
        yVar.f439508f = str2;
        yVar.f439510h = i18;
        yVar.f439509g = i17;
        yVar.f439507e = i16;
        zVar.f439511d = yVar;
        lVar.f66574a = zVar;
        lVar.f66575b = new yt2.b0();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/quickcontentinteract";
        lVar.f66577d = 1670;
        ((rd5.t0) rd5.t0.f344539d).g(new b0(interactiveMsgMRecycleView, lVar));
    }

    public LinkedList<String> getQuickReplyList() {
        return this.f133061i2;
    }

    public f0 getmAdapter() {
        return this.f133053a2;
    }

    public Context getmContext() {
        return this.Y1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        IListenerMStorage.e(GameMessageStorageNotifyEvent.class.getName(), this.f133063k2);
        m2.j("MicroMsg.InteractiveMsgMRecycleView", "onAttachedToWindow", null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        IListenerMStorage.f(GameMessageStorageNotifyEvent.class.getName(), this.f133063k2);
        super.onDetachedFromWindow();
    }

    public final void p1(ImageView imageView, String str, float f16) {
        aw2.v vVar = new aw2.v();
        vVar.f10142a = false;
        vVar.f10148g = f16;
        aw2.y.a().e(imageView, str, vVar.a(), new c0(this, str));
    }

    public void q1() {
        if (this.f133053a2 == null) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).h(new w(this), "InteractiveMsg");
    }

    public void setFromMsgId(String str) {
        this.f133057e2 = str;
    }

    public void setQuickReplyList(LinkedList<String> linkedList) {
        this.f133061i2 = linkedList;
    }

    public void setmContext(Context context) {
        this.Y1 = context;
    }

    public void setmFromScene(int i16) {
        this.Z1 = i16;
        this.f133054b2 = new mn0.h(30, getClass());
        this.f133055c2 = new j1(i16, new t(this));
        Context context = getmContext();
        ((rd5.t0) rd5.t0.f344539d).h(new y(this, context), "InteractiveMsg");
    }

    public InteractiveMsgMRecycleView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f133061i2 = new LinkedList();
        this.f133062j2 = new HashSet();
        this.f133063k2 = new IListenerMStorage() { // from class: com.tencent.mm.plugin.game.ui.message.InteractiveMsgMRecycleView.4
            public AnonymousClass4() {
            }

            @Override // com.tencent.mm.pluginsdk.event.IListenerMStorage
            public void d(IEvent iEvent) {
                if (iEvent instanceof GameMessageStorageNotifyEvent) {
                    InteractiveMsgMRecycleView interactiveMsgMRecycleView = InteractiveMsgMRecycleView.this;
                    interactiveMsgMRecycleView.getClass();
                    ((rd5.t0) rd5.t0.f344539d).g(new v(interactiveMsgMRecycleView));
                }
            }
        };
    }
}
