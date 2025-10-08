package fk2;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class a1 {
    public a1(kotlin.jvm.internal.i iVar) {
    }

    public final LinkedList a(int i16) {
        if (i16 != 4) {
            return null;
        }
        LinkedList linkedList = f1.I;
        f1.I = new LinkedList();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ImportantFeedFlowReporter", "streamCgiStats returnList " + linkedList.size(), null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return linkedList;
    }
}
