package ey1;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import f4.d;
import fy1.k;
import h65.j;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.js4;
import wq4.sm3;
import wq4.tm3;
import wq4.vt3;

/* loaded from: classes14.dex */
public abstract class b {
    public static void a(Object obj, js4 js4Var, sm3 sm3Var, boolean z16, boolean z17) {
        vt3 vt3Var;
        if (obj == null || TextUtils.isEmpty(js4Var.f402672d) || TextUtils.isEmpty(js4Var.f402673e)) {
            return;
        }
        if ("0".equals(js4Var.f402674f)) {
            if (!z17) {
                return;
            }
        } else if ("2".equals(js4Var.f402674f) && z17) {
            return;
        }
        vt3 vt3Var2 = js4Var.f402676h;
        tm3 tm3VarB = b(obj, js4Var.f402675g, vt3Var2 == null ? js4Var.f402673e : vt3Var2.f412841f, js4Var.f402673e);
        if (tm3VarB == null) {
            if (!z16 && (vt3Var = js4Var.f402676h) != null && !TextUtils.isEmpty(vt3Var.f412841f)) {
                k.b(158L);
            }
            String str = js4Var.f402672d;
            String str2 = js4Var.f402673e;
            tm3VarB = b(obj, str, str2, str2);
            if (tm3VarB == null) {
                return;
            }
        }
        if (z16) {
            sm3Var.f410017m.add(tm3VarB);
        } else {
            sm3Var.f410015h.add(tm3VarB);
            k.b(135L);
        }
    }

    public static tm3 b(Object obj, String str, String str2, String str3) {
        ArrayList<d> arrayList = new ArrayList();
        try {
            for (String str4 : str2.split(",")) {
                String[] strArrSplit = str4.split("\\|");
                arrayList.add(new d(strArrSplit[0], strArrSplit[1]));
            }
        } catch (Exception unused) {
            arrayList = null;
        }
        if (arrayList == null) {
            return null;
        }
        try {
            Class<?> cls = Class.forName(str);
            Class<?> cls2 = cls;
            Object obj2 = obj;
            for (d dVar : arrayList) {
                if (dVar != null) {
                    String str5 = (String) dVar.f225778a;
                    String str6 = (String) dVar.f225779b;
                    if (str5 != null && !str5.isEmpty() && str6 != null && !str6.isEmpty()) {
                        Field declaredField = cls2.getDeclaredField(str5);
                        declaredField.setAccessible(true);
                        obj2 = declaredField.get(obj2);
                        if (str6.startsWith("[")) {
                            h65.b bVarC = c(str6);
                            if (bVarC != null) {
                                int iIntValue = ((Integer) bVarC.a(1)).intValue();
                                Object[] objArr = (Object[]) obj2;
                                if (objArr != null && objArr.length > 0 && iIntValue < objArr.length) {
                                    obj2 = objArr[iIntValue];
                                    cls2 = Class.forName((String) bVarC.a(0));
                                }
                                m2.e("HABBYGE-MALI.HellSessionParamUtil", "array == null || array.length <= 0", null);
                                return null;
                            }
                        } else if (str6.startsWith("Ljava/util/List;")) {
                            h65.b bVarD = d(str6, "Ljava/util/List;");
                            if (bVarD != null) {
                                List list = (List) obj2;
                                try {
                                    int i16 = Integer.parseInt((String) bVarD.a(1));
                                    if (list != null && !list.isEmpty() && i16 < list.size()) {
                                        obj2 = list.get(i16);
                                        cls2 = Class.forName((String) bVarD.a(0));
                                    }
                                    m2.e("HABBYGE-MALI.HellSessionParamUtil", "list.isEmpty", null);
                                    return null;
                                } catch (NumberFormatException e16) {
                                    m2.n("HABBYGE-MALI.HellSessionParamUtil", e16, "SessionParam, Ljava/util/List;, crash", new Object[0]);
                                    return null;
                                }
                            }
                        } else if (str6.startsWith("Ljava/util/ArrayList;")) {
                            h65.b bVarD2 = d(str6, "Ljava/util/ArrayList;");
                            if (bVarD2 != null) {
                                ArrayList arrayList2 = (ArrayList) obj2;
                                try {
                                    int i17 = Integer.parseInt((String) bVarD2.a(1));
                                    if (arrayList2 != null && !arrayList2.isEmpty() && i17 < arrayList2.size()) {
                                        obj2 = arrayList2.get(i17);
                                        cls2 = Class.forName((String) bVarD2.a(0));
                                    }
                                    return null;
                                } catch (NumberFormatException e17) {
                                    m2.n("HABBYGE-MALI.HellSessionParamUtil", e17, "SessionParam, Ljava/util/ArrayList;, crash", new Object[0]);
                                    return null;
                                }
                            }
                        } else if (str6.startsWith("Ljava/util/LinkedList;")) {
                            h65.b bVarD3 = d(str6, "Ljava/util/LinkedList;");
                            if (bVarD3 != null) {
                                LinkedList linkedList = (LinkedList) obj2;
                                try {
                                    int i18 = Integer.parseInt((String) bVarD3.a(1));
                                    if (linkedList != null && !linkedList.isEmpty() && i18 < linkedList.size()) {
                                        obj2 = linkedList.get(i18);
                                        cls2 = Class.forName((String) bVarD3.a(0));
                                    }
                                    return null;
                                } catch (NumberFormatException e18) {
                                    m2.n("HABBYGE-MALI.HellSessionParamUtil", e18, "_doParse, Ljava/util/LinkedList;, crash", new Object[0]);
                                    return null;
                                }
                            }
                        } else if (str6.startsWith("Ljava/util/Map;")) {
                            h65.b bVarD4 = d(str6, "Ljava/util/Map;");
                            if (bVarD4 != null) {
                                Map map = (Map) obj2;
                                if (map == null || map.isEmpty() || (obj2 = map.get(bVarD4.a(1))) == null) {
                                    return null;
                                }
                                cls2 = Class.forName((String) bVarD4.a(0));
                            }
                        } else if (str6.startsWith("Ljava/util/HashMap;")) {
                            h65.b bVarD5 = d(str6, "Ljava/util/HashMap;");
                            if (bVarD5 != null) {
                                HashMap map2 = (HashMap) obj2;
                                if (map2 == null || map2.isEmpty() || (obj2 = map2.get(bVarD5.a(1))) == null) {
                                    return null;
                                }
                                cls2 = Class.forName((String) bVarD5.a(0));
                            }
                        } else {
                            cls2 = Class.forName(str6);
                        }
                    }
                }
            }
            if (obj2 == null) {
                m2.e("HABBYGE-MALI.HellSessionParamUtil", "SessionParams, object == NULL !!", null);
                return null;
            }
            tm3 tm3Var = new tm3();
            String strValueOf = String.valueOf(obj2);
            if (obj2 instanceof Long) {
                strValueOf = fx1.b.s(x8.U(strValueOf, 0L));
            }
            m2.j("HABBYGE-MALI.HellSessionParamUtil", "SessionParams, value: %s, %s", strValueOf, str3);
            tm3Var.f410865d = strValueOf;
            tm3Var.f410866e = str3;
            return tm3Var;
        } catch (Exception unused2) {
            return null;
        }
    }

    public static h65.b c(String str) {
        h65.b bVarE = e(str);
        if (bVarE == null) {
            return null;
        }
        try {
            return j.c(str.substring(str.indexOf("[") + 1, ((Integer) bVarE.a(1)).intValue()), Integer.valueOf(Integer.parseInt((String) bVarE.a(0))));
        } catch (NumberFormatException e16) {
            m2.n("HABBYGE-MALI.HellSessionParamUtil", e16, "HellPageParamsCatcher, getClassNameAndIndexOfArray", new Object[0]);
            return null;
        }
    }

    public static h65.b d(String str, String str2) {
        h65.b bVarE = e(str);
        if (bVarE == null) {
            return null;
        }
        return j.c(str.substring(str2.length(), ((Integer) bVarE.a(1)).intValue()), (String) bVarE.a(0));
    }

    public static h65.b e(String str) {
        int iLastIndexOf = str.lastIndexOf("@");
        if (iLastIndexOf <= 0 || iLastIndexOf >= str.length() - 1) {
            return null;
        }
        return j.c(str.substring(iLastIndexOf + 1), Integer.valueOf(iLastIndexOf));
    }
}
