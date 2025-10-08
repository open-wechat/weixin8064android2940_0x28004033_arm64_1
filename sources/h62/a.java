package h62;

import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.LinkedList;
import ph5.c0;
import ph5.n0;
import wq4.e16;
import wq4.on;
import wq4.pe0;
import wq4.qe0;
import wq4.se0;
import wq4.tx3;
import wq4.ux3;
import wq4.ve0;

/* loaded from: classes13.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final String a(e16 configData) {
        pe0 pe0Var;
        LinkedList linkedList;
        LinkedList linkedList2;
        kotlin.jvm.internal.o.g(configData, "configData");
        StringBuilder sb6 = new StringBuilder("targetType:" + configData.f397840d + ",outputRect:" + configData.f397842f.f408984d + '-' + configData.f397842f.f408985e + '-' + configData.f397842f.f408986f + '-' + configData.f397842f.f408987g + ",safeRect:" + configData.f397843g.f411559d + '-' + configData.f397843g.f411560e + '-' + configData.f397843g.f411561f + '-' + configData.f397843g.f411562g + ", editorItemScale:" + configData.f397841e);
        int i16 = configData.f397840d;
        if (i16 == 1) {
            qe0 qe0Var = configData.f397844h;
            ve0 ve0Var = (qe0Var == null || (linkedList2 = qe0Var.f408220d) == null) ? null : (ve0) n0.X(linkedList2);
            StringBuilder sb7 = new StringBuilder("\ttext xPercent:");
            sb7.append(ve0Var != null ? Float.valueOf(ve0Var.f412432d) : null);
            sb7.append(",yPercent:");
            sb7.append(ve0Var != null ? Float.valueOf(ve0Var.f412433e) : null);
            sb7.append(",scale:");
            sb7.append(ve0Var != null ? Float.valueOf(ve0Var.f412437i) : null);
            sb6.append(sb7.toString());
        } else if (i16 == 2) {
            qe0 qe0Var2 = configData.f397844h;
            se0 se0Var = (qe0Var2 == null || (linkedList = qe0Var2.f408221e) == null) ? null : (se0) n0.X(linkedList);
            StringBuilder sb8 = new StringBuilder("\tpicture xPercent:");
            sb8.append(se0Var != null ? Float.valueOf(se0Var.f409825d) : null);
            sb8.append(",yPercent:");
            sb8.append(se0Var != null ? Float.valueOf(se0Var.f409826e) : null);
            sb8.append(",scale:");
            sb8.append(se0Var != null ? Float.valueOf(se0Var.f409827f) : null);
            sb8.append(",enable scale:");
            if (se0Var != null && (pe0Var = se0Var.f409833o) != null) {
                objValueOf = Boolean.valueOf(pe0Var.f407306d);
            }
            sb8.append(objValueOf);
            sb6.append(sb8.toString());
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final String b(qe0 qe0Var) {
        if (qe0Var == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        LinkedList linkedList = qe0Var.f408220d;
        if (linkedList != null) {
            int i16 = 0;
            for (Object obj : linkedList) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    c0.p();
                    throw null;
                }
                ve0 ve0Var = (ve0) obj;
                StringBuilder sb7 = new StringBuilder(MimeTypes.BASE_TYPE_TEXT);
                sb7.append(i16);
                sb7.append(':');
                sb7.append(ve0Var.f412439n);
                sb7.append(",stickerId:");
                on onVar = ve0Var.f412444s;
                sb7.append(onVar != null ? onVar.f406681d : null);
                sb7.append(",xPercent:");
                sb7.append(ve0Var.f412432d);
                sb7.append(",yPercent:");
                sb7.append(ve0Var.f412433e);
                sb7.append(",scale:");
                sb7.append(ve0Var.f412437i);
                sb7.append(",width:");
                sb7.append(ve0Var.f412440o);
                sb7.append(",height:");
                sb7.append(ve0Var.f412441p);
                sb7.append(';');
                sb6.append(sb7.toString());
                i16 = i17;
            }
        }
        LinkedList linkedList2 = qe0Var.f408221e;
        if (linkedList2 != null) {
            int i18 = 0;
            for (Object obj2 : linkedList2) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    c0.p();
                    throw null;
                }
                se0 se0Var = (se0) obj2;
                StringBuilder sb8 = new StringBuilder("pic");
                sb8.append(i18);
                sb8.append(':');
                sb8.append(se0Var.f409829h);
                sb8.append(",stickerId:");
                on onVar2 = se0Var.f409834p;
                sb8.append(onVar2 != null ? onVar2.f406681d : null);
                sb8.append(",xPercent:");
                sb8.append(se0Var.f409825d);
                sb8.append(",yPercent:");
                sb8.append(se0Var.f409826e);
                sb8.append(",scale:");
                sb8.append(se0Var.f409827f);
                sb8.append(",width:");
                sb8.append(se0Var.f409831m);
                sb8.append(",height:");
                sb8.append(se0Var.f409832n);
                sb8.append(';');
                sb6.append(sb8.toString());
                i18 = i19;
            }
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final String c(LinkedList linkedList) {
        int i16 = 0;
        if (linkedList == null || linkedList.isEmpty()) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        for (Object obj : linkedList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            sb6.append("index:" + i16 + ",resource:" + g.f259258u.d((ux3) obj) + ";\t");
            i16 = i17;
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final String d(ux3 ux3Var) {
        kotlin.jvm.internal.o.g(ux3Var, "<this>");
        StringBuilder sb6 = new StringBuilder("id:");
        sb6.append(ux3Var.getString(0));
        sb6.append(",name:");
        sb6.append(ux3Var.getString(1));
        sb6.append(",thumbUrl:");
        sb6.append(ux3Var.getString(2));
        sb6.append(",businessData:");
        sb6.append(ux3Var.getString(5));
        sb6.append(",firstMediaMd5:");
        LinkedList list = ux3Var.getList(4);
        kotlin.jvm.internal.o.f(list, "getMedia(...)");
        tx3 tx3Var = (tx3) n0.X(list);
        sb6.append(tx3Var != null ? tx3Var.getString(2) : null);
        String string = new StringBuilder(sb6.toString()).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
