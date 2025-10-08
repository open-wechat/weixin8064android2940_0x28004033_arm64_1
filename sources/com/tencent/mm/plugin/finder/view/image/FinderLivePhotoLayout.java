package com.tencent.mm.plugin.finder.view.image;

import ah0.v;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import b74.c;
import b74.d;
import b74.i;
import b74.q;
import b74.s;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.viewmodel.component.ia0;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import d05.u;
import di5.a;
import di5.p;
import dm.n;
import fo2.j;
import fo2.k;
import fo2.m;
import j42.w;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oe2.p4;
import oe2.s4;
import oh5.g;
import oh5.h;
import pp2.f5;
import pp2.ma;
import s65.a1;
import wq4.hw1;
import wq4.q04;
import xm2.ha;
import xm2.o9;
import xm2.oa;
import xm2.u8;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u001b\b\u0016\u0012\u0006\u0010(\u001a\u00020'\u0012\b\u0010*\u001a\u0004\u0018\u00010)\u00a2\u0006\u0004\b+\u0010,B#\b\u0016\u0012\u0006\u0010(\u001a\u00020'\u0012\b\u0010*\u001a\u0004\u0018\u00010)\u0012\u0006\u0010.\u001a\u00020-\u00a2\u0006\u0004\b+\u0010/J\b\u0010\u0006\u001a\u00020\u0005H\u0002R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R6\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010&\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%\u00a8\u00060"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/image/FinderLivePhotoLayout;", "Landroid/widget/FrameLayout;", "Lxm2/u8;", "Lxm2/oa;", "Lpp2/ma;", "", "getFTPPTag", "Landroid/widget/ImageView;", "d", "Loh5/g;", "getThumbView", "()Landroid/widget/ImageView;", "thumbView", "Lkotlin/Function0;", "Loh5/f0;", "f", "Ldi5/a;", "getOnPlayCompleteListener", "()Ldi5/a;", "setOnPlayCompleteListener", "(Ldi5/a;)V", "onPlayCompleteListener", "Lkotlin/Function2;", "", "g", "Ldi5/p;", "getOnProgressMsListener", "()Ldi5/p;", "setOnProgressMsListener", "(Ldi5/p;)V", "onProgressMsListener", "Lxm2/o9;", "i", "Lxm2/o9;", "getVideoView", "()Lxm2/o9;", "setVideoView", "(Lxm2/o9;)V", "videoView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLivePhotoLayout extends FrameLayout implements u8, oa, ma {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g thumbView;

    /* renamed from: e, reason: collision with root package name */
    public String f124383e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public a onPlayCompleteListener;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public p onProgressMsListener;

    /* renamed from: h, reason: collision with root package name */
    public final ia0 f124386h;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public o9 videoView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLivePhotoLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.thumbView = h.a(new m(this));
        this.f124383e = "";
        this.f124386h = (ia0) u.f207372a.e(f5.class).c(ia0.class);
        setTag("Finder.LivePhotoLayout");
        setId(R.id.svu);
        setImportantForAccessibility(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getFTPPTag, reason: from getter */
    public final String getF124383e() {
        return this.f124383e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getThumbView() {
        Object value = this.thumbView.getValue();
        o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    @Override // xm2.pa
    public void A(ha haVar, b74.a aVar) {
    }

    @Override // xm2.oa
    public void B(int i16, int i17, s4 video) {
        o.g(video, "video");
    }

    @Override // xm2.pa
    public void C(q04 q04Var, long j16) {
        a1.f(new j(this, "onFirstVideoFrameRendered"));
    }

    @Override // xm2.oa
    public void D(int i16, s4 video, dm.g gVar) {
        o.g(video, "video");
    }

    @Override // xm2.pa
    public void E(q04 q04Var) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        a aVar = this.onPlayCompleteListener;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // xm2.pa
    public void G(q04 q04Var, b74.a aVar) {
    }

    @Override // xm2.pa
    public void H(q04 q04Var, long j16, aq2.a aVar) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
    }

    public final void L(q04 media, FeedData feedData) {
        o.g(media, "media");
        o.g(feedData, "feedData");
        hw1 hw1Var = (hw1) media.getCustom(67);
        if (hw1Var == null) {
            return;
        }
        int iIndexOfChild = indexOfChild(getThumbView()) + 1;
        f fVarFromProtobuf = new q04().fromProtobuf(media.toByteArray());
        o.e(fVarFromProtobuf, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.LocalFinderMedia");
        q04 q04Var = (q04) fVarFromProtobuf;
        q04Var.set(0, hw1Var.getString(0));
        q04Var.set(18, hw1Var.getString(5));
        q04Var.set(17, hw1Var.getString(8));
        q04Var.set(4, Float.valueOf(hw1Var.getFloat(1)));
        q04Var.set(5, Float.valueOf(hw1Var.getFloat(2)));
        p4 p4Var = new p4(q04Var, f40.f119623g, "xV0", 0, 0, null, false, null, 248, null);
        String strValueOf = String.valueOf(hashCode());
        int position = feedData.getPosition();
        String string = p4Var.f319079e.getString(9);
        if (string == null) {
            string = "";
        }
        String strT = v.t(feedData.getFeedId());
        String description = feedData.getDescription();
        String nickName = feedData.getNickName();
        String str = "FLPL." + position + '.' + w.k(description, 0, 0, 3, null) + '.' + w.k(strValueOf, 0, 0, 3, null);
        this.f124383e = str;
        m2.j(str, "initFTPPTag from prepare pos:" + position + " mediaId:" + string + " feedId:" + strT + " nickName:" + nickName + " description:" + description + " finderVideoLayoutHashCode:" + strValueOf, null);
        ia0.I1(this.f124386h, this, iIndexOfChild, p4Var, false, new k(this, p4Var, feedData), 8, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
    }

    @Override // xm2.pa
    public void b(float f16) {
    }

    @Override // pp2.ma
    public void b3(int i16, int i17) {
    }

    @Override // xm2.u8
    public void c(i data) {
        o.g(data, "data");
    }

    @Override // xm2.pa
    public void d(q04 q04Var) {
    }

    @Override // xm2.pa
    public void g(q04 q04Var, ha haVar, int i16, d dVar) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
    }

    public final a getOnPlayCompleteListener() {
        return this.onPlayCompleteListener;
    }

    public final p getOnProgressMsListener() {
        return this.onProgressMsListener;
    }

    public final o9 getVideoView() {
        return this.videoView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
    }

    @Override // xm2.u8
    public void i(c data) {
        o.g(data, "data");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
        a1.f(new j(this, "onVideoFirstFrameDraw"));
    }

    @Override // xm2.pa
    public void j(q04 q04Var, s sVar) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
    }

    @Override // xm2.oa
    public void m(s4 video) {
        o.g(video, "video");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
    }

    @Override // xm2.oa
    public void o(String mediaId, int i16, int i17) {
        o.g(mediaId, "mediaId");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
    }

    @Override // xm2.pa
    public void p(q04 q04Var, ha haVar, int i16) {
    }

    @Override // xm2.oa
    public void q(s4 video, n nVar, dm.g gVar) {
        o.g(video, "video");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
    }

    @Override // xm2.pa
    public void s(q04 q04Var, long j16, long j17) {
        p pVar = this.onProgressMsListener;
        if (pVar != null) {
            pVar.invoke(Long.valueOf(j16), Long.valueOf(j17));
        }
    }

    public final void setOnPlayCompleteListener(a aVar) {
        this.onPlayCompleteListener = aVar;
    }

    public final void setOnProgressMsListener(p pVar) {
        this.onProgressMsListener = pVar;
    }

    public final void setVideoView(o9 o9Var) {
        this.videoView = o9Var;
    }

    @Override // xm2.pa
    public void t(q04 q04Var, ha haVar, int i16) {
    }

    @Override // xm2.u8
    public void w(b74.p data) {
        o.g(data, "data");
    }

    @Override // xm2.pa
    public void x(q04 q04Var) {
    }

    @Override // xm2.pa
    public void y(q04 q04Var, int i16, int i17, q qVar) {
    }

    @Override // xm2.oa
    public void z(int i16, int i17, s4 video, boolean z16) {
        o.g(video, "video");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLivePhotoLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.thumbView = h.a(new m(this));
        this.f124383e = "";
        this.f124386h = (ia0) u.f207372a.e(f5.class).c(ia0.class);
        setTag("Finder.LivePhotoLayout");
        setId(R.id.svu);
        setImportantForAccessibility(2);
    }
}
