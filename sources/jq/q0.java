package jq;

import android.os.Bundle;
import com.tencent.mm.emoji.sync.EmojiSyncLoaderIPC$EmojiSyncData;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class q0 implements b1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f281987a;

    /* renamed from: b, reason: collision with root package name */
    public final String f281988b;

    /* renamed from: c, reason: collision with root package name */
    public int f281989c;

    /* renamed from: d, reason: collision with root package name */
    public int f281990d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f281991e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f281992f = new LinkedList();

    public q0(int i16) {
        this.f281987a = i16;
        this.f281988b = "MicroMsg.EmojiSyncLoaderIPC";
        if (i16 == 1) {
            this.f281988b = "MicroMsg.EmojiSyncLoaderIPC_capture";
        } else {
            this.f281988b = "MicroMsg.EmojiSyncLoaderIPC_custom";
        }
        Bundle bundle = new Bundle();
        bundle.putInt("custom_type", i16);
        com.tencent.mm.ipcinvoker.d0.d(a3.f181961b, bundle, c1.class, new l0(this));
    }

    @Override // jq.b1
    public int a() {
        return this.f281989c;
    }

    @Override // jq.b1
    public void b(boolean z16) {
    }

    @Override // jq.b1
    public void c() {
        m2.j(this.f281988b, "loadMore: ", null);
        Bundle bundle = new Bundle();
        bundle.putInt("custom_type", this.f281987a);
        com.tencent.mm.ipcinvoker.d0.f(a3.f181961b, bundle, d1.class);
    }

    @Override // jq.b1
    public void d(e0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        ah0.v.V(new o0(this, callback));
    }

    @Override // jq.b1
    public void destroy() {
    }

    @Override // jq.b1
    public boolean e() {
        return !this.f281991e;
    }

    @Override // jq.b1
    public void f(e0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        ah0.v.V(new n0(this, callback));
    }

    @Override // jq.b1
    public int g() {
        return this.f281990d;
    }

    public final void h(EmojiSyncLoaderIPC$EmojiSyncData emojiSyncLoaderIPC$EmojiSyncData) {
        StringBuilder sb6 = new StringBuilder("updateData: ");
        sb6.append(emojiSyncLoaderIPC$EmojiSyncData != null ? Integer.valueOf(emojiSyncLoaderIPC$EmojiSyncData.f61822f) : null);
        m2.j(this.f281988b, sb6.toString(), null);
        if (emojiSyncLoaderIPC$EmojiSyncData == null) {
            return;
        }
        this.f281989c = emojiSyncLoaderIPC$EmojiSyncData.f61822f;
        this.f281990d = emojiSyncLoaderIPC$EmojiSyncData.f61823g;
        this.f281991e = emojiSyncLoaderIPC$EmojiSyncData.f61824h;
        ah0.v.V(new p0(this));
    }

    @Override // jq.b1
    public void init() {
    }
}
