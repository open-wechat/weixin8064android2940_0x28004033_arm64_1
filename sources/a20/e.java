package a20;

import b20.i;
import bv4.w;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import vv2.c0;
import vv2.y5;

@cv4.b
/* loaded from: classes6.dex */
public class e extends w implements i {
    public List aa() {
        if (com.tencent.mm.plugin.game.commlib.i.e() != null) {
            c0 c0Var = com.tencent.mm.plugin.game.commlib.i.f130976a.DownloadIntercept;
            if (c0Var != null) {
                LinkedList<y5> linkedList = c0Var.f386305d;
                if (!x8.L0(linkedList)) {
                    ArrayList arrayList = new ArrayList();
                    for (y5 y5Var : linkedList) {
                        if (y5Var != null && !x8.K0(y5Var.f386925d)) {
                            arrayList.add(y5Var.f386925d);
                        }
                    }
                    return arrayList;
                }
            }
        } else {
            com.tencent.mm.plugin.game.commlib.i.s();
        }
        return null;
    }
}
