package cx1;

import com.eclipsesource.mmv8.V8Array;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kw1.i;
import ym5.l;

/* loaded from: classes8.dex */
public class b extends bx1.a {

    /* renamed from: a */
    public tw1.a f206675a;

    /* renamed from: b */
    public final Map f206676b = new HashMap();

    @Override // bx1.b
    public String a() {
        return "read_edge_db_data";
    }

    @Override // bx1.b
    public Object b(V8Array v8Array) {
        List<List> listB;
        if (v8Array != null && v8Array.length() >= 1) {
            String string = v8Array.getString(0);
            i.a("EdgeComputingJsApiBase", "[EdgeComputingJsApiReadEdgeDBData] logic, sql : " + string);
            if (l.e(string)) {
                return null;
            }
            Map map = this.f206676b;
            if (((HashMap) map).containsKey(string)) {
                listB = (List) ((HashMap) map).get(string);
            } else {
                if (this.f206675a == null) {
                    this.f206675a = new tw1.a();
                }
                listB = this.f206675a.b("Edge.db", string);
                ((HashMap) map).put(string, listB);
            }
            if (listB != null && listB.size() > 0) {
                StringBuilder sb6 = new StringBuilder();
                for (List<String> list : listB) {
                    if (list != null && list.size() > 0) {
                        if (sb6.length() > 0) {
                            sb6.append(";");
                        }
                        int i16 = 0;
                        for (String strO : list) {
                            if (strO == null) {
                                strO = "";
                            }
                            if (l.a(strO, ",")) {
                                strO = l.o(strO, ",", "\\#");
                            }
                            if (l.a(strO, ";")) {
                                strO = l.o(strO, ";", "\\$");
                            }
                            sb6.append(strO);
                            if (i16 < list.size() - 1) {
                                sb6.append(",");
                            }
                            i16++;
                        }
                    }
                }
                return sb6.toString();
            }
        }
        return null;
    }

    @Override // bx1.b
    public int getType() {
        return 5;
    }

    @Override // bx1.b
    public void release() {
        ((HashMap) this.f206676b).clear();
        tw1.a aVar = this.f206675a;
        if (aVar != null) {
            aVar.c();
            this.f206675a = null;
        }
    }
}
