package nk0;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.k5;
import com.tencent.mm.plugin.magicbrush.w3;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final m f312472d = new m();

    public m() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(((k5) ((w3) n0.c(w3.class))).ma("MagicSclPublicService"));
        linkedList.add(new com.tencent.mm.magicbrush.plugin.scl.jsapi.c());
        linkedList.add(new com.tencent.mm.magicbrush.plugin.scl.jsapi.touch.f());
        linkedList.add(new com.tencent.mm.magicbrush.plugin.scl.jsapi.cover.c());
        return new c0(linkedList);
    }
}
