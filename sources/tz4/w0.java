package tz4;

import com.tencent.mm.ui.tools.l2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class w0 {

    /* renamed from: a */
    public final di5.a f368518a;

    /* renamed from: b */
    public String f368519b = "UIBlock";

    /* renamed from: c */
    public final List f368520c = new ArrayList();

    /* renamed from: d */
    public final List f368521d = new ArrayList();

    /* renamed from: e */
    public final List f368522e = new ArrayList();

    /* renamed from: f */
    public long f368523f;

    static {
        new t0(null);
    }

    public w0(di5.a aVar) {
        this.f368518a = aVar;
    }

    public static final w0 a(com.tencent.mm.ui.chatting.viewitems.g0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        return new w0(new s0(holder));
    }

    public final void b(l2 blocks, q0 adapter) {
        kotlin.jvm.internal.o.g(blocks, "blocks");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        di5.a aVar = this.f368518a;
        if (aVar != null) {
            blocks.a(adapter.a((com.tencent.mm.ui.chatting.viewitems.g0) aVar.invoke()));
            return;
        }
        if (ny4.b.a()) {
            ((ArrayList) this.f368521d).add(Integer.valueOf(new Throwable().getStackTrace()[1].getLineNumber()));
        }
        ((ArrayList) this.f368520c).add(new u0(blocks, adapter));
    }

    public final void c(di5.l block) {
        kotlin.jvm.internal.o.g(block, "block");
        di5.a aVar = this.f368518a;
        if (aVar != null) {
            block.invoke(aVar.invoke());
            return;
        }
        if (ny4.b.a()) {
            ((ArrayList) this.f368521d).add(Integer.valueOf(new Throwable().getStackTrace()[1].getLineNumber()));
        }
        ((ArrayList) this.f368520c).add(block);
    }

    public final void d(r0 block) {
        kotlin.jvm.internal.o.g(block, "block");
        di5.a aVar = this.f368518a;
        if (aVar != null) {
            block.a((com.tencent.mm.ui.chatting.viewitems.g0) aVar.invoke());
            return;
        }
        if (ny4.b.a()) {
            ((ArrayList) this.f368521d).add(Integer.valueOf(new Throwable().getStackTrace()[1].getLineNumber()));
        }
        ((ArrayList) this.f368520c).add(new v0(block));
    }
}
