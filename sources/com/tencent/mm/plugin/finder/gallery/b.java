package com.tencent.mm.plugin.finder.gallery;

import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class b {
    public b(kotlin.jvm.internal.i iVar) {
    }

    public final d a(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        ArrayList<Integer> integerArrayListExtra = intent.getIntegerArrayListExtra("TAB_LIST");
        if (integerArrayListExtra == null) {
            integerArrayListExtra = new ArrayList<>();
        }
        int intExtra = intent.getIntExtra("BIZ_SCENE", 0);
        byte[] byteArrayExtra = intent.getByteArrayExtra("EXT_BUFF");
        FinderObject finderObject = new FinderObject();
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("LAST_SELECTED_OBJECT");
        if (byteArrayExtra2 == null) {
            finderObject = null;
        } else {
            try {
                finderObject.parseFrom(byteArrayExtra2);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        m2.j("Finder.FinderGalleryConfig", "createGalleryConfig, bizScene:" + intExtra + ", tabList size:" + integerArrayListExtra.size() + ", extBuff:" + byteArrayExtra, null);
        if (intExtra == 1) {
            return new n0(new a(integerArrayListExtra, intExtra, byteArrayExtra, finderObject));
        }
        if (intExtra == 2) {
            return new e0(new a(integerArrayListExtra, intExtra, byteArrayExtra, finderObject));
        }
        if (intExtra == 3) {
            return new g0(new a(integerArrayListExtra, intExtra, byteArrayExtra, finderObject));
        }
        if (intExtra != 6) {
            return intExtra != 7 ? new m(new a(integerArrayListExtra, intExtra, byteArrayExtra, finderObject)) : new v(new a(integerArrayListExtra, intExtra, byteArrayExtra, finderObject));
        }
        a aVar = new a(integerArrayListExtra, intExtra, byteArrayExtra, finderObject);
        aVar.f105512e = intent.getIntExtra("MINI_DURATION", 0) * 1000;
        aVar.f105513f = intent.getIntExtra("MAX_DURATION", 0) * 1000;
        return new y(aVar);
    }
}
