package e74;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.thumbplayer.view.recycler.MMRecyclerVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.o;
import nt0.kc;
import ph5.n0;

/* loaded from: classes4.dex */
public final class f implements b {

    /* renamed from: a */
    public final AppCompatActivity f219567a;

    /* renamed from: b */
    public final int f219568b;

    /* renamed from: c */
    public final String f219569c;

    /* renamed from: d */
    public final String f219570d;

    /* renamed from: e */
    public final ConcurrentLinkedDeque f219571e;

    /* renamed from: f */
    public final ConcurrentHashMap f219572f;

    public f(AppCompatActivity activity, int i16, int i17) {
        o.g(activity, "activity");
        this.f219567a = activity;
        this.f219568b = i16;
        this.f219569c = "TP.Recycler";
        this.f219570d = "MicroMsg.TP.MMVideoLayoutRecycler";
        this.f219571e = new ConcurrentLinkedDeque();
        this.f219572f = new ConcurrentHashMap();
    }

    public a a() {
        String str;
        ConcurrentLinkedDeque concurrentLinkedDeque = this.f219571e;
        MMRecyclerVideoLayout mMRecyclerVideoLayout = (MMRecyclerVideoLayout) n0.W(concurrentLinkedDeque);
        if (mMRecyclerVideoLayout != null) {
            concurrentLinkedDeque.remove(mMRecyclerVideoLayout);
            str = "from idle queue";
        } else {
            mMRecyclerVideoLayout = new MMRecyclerVideoLayout(this.f219567a);
            str = "from create";
        }
        mMRecyclerVideoLayout.setId(this.f219568b);
        this.f219572f.put(mMRecyclerVideoLayout, Long.valueOf(kc.c()));
        m2.j(this.f219570d, "getOrCreateVideoLayout ".concat(str), null);
        return mMRecyclerVideoLayout;
    }
}
