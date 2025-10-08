package bh;

import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import dh.c2;
import dh.m;

/* loaded from: classes11.dex */
public class a extends c2 {
    @Override // dh.c2
    public Object a() {
        String strS = m.s();
        return strS.contains(":") ? strS.substring(strS.lastIndexOf(":") + 1) : FlattProperty.PROC_MM;
    }
}
