package rj5;

import androidx.exifinterface.media.ExifInterface;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.n0;
import wk5.i0;

/* loaded from: classes12.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final String f346660a = n0.e0(c0.i('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);

    /* renamed from: b, reason: collision with root package name */
    public static final Map f346661b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listI = c0.i("Boolean", "Z", "Char", "C", "Byte", "B", "Short", ExifInterface.LATITUDE_SOUTH, "Int", "I", "Float", "F", "Long", "J", "Double", "D");
        int iA = xh5.b.a(0, listI.size() - 1, 2);
        if (iA >= 0) {
            int i16 = 0;
            while (true) {
                StringBuilder sb6 = new StringBuilder();
                String str = f346660a;
                sb6.append(str);
                sb6.append('/');
                sb6.append((String) listI.get(i16));
                int i17 = i16 + 1;
                linkedHashMap.put(sb6.toString(), listI.get(i17));
                linkedHashMap.put(str + '/' + ((String) listI.get(i16)) + "Array", "[" + ((String) listI.get(i17)));
                if (i16 == iA) {
                    break;
                } else {
                    i16 += 2;
                }
            }
        }
        linkedHashMap.put(f346660a + "/Unit", ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        a(linkedHashMap, "Any", "java/lang/Object");
        a(linkedHashMap, "Nothing", "java/lang/Void");
        a(linkedHashMap, "Annotation", "java/lang/annotation/Annotation");
        for (String str2 : c0.i("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            a(linkedHashMap, str2, "java/lang/" + str2);
        }
        for (String str3 : c0.i("Iterator", "Collection", "List", "Set", "Map", "ListIterator")) {
            a(linkedHashMap, "collections/" + str3, "java/util/" + str3);
            a(linkedHashMap, "collections/Mutable" + str3, "java/util/" + str3);
        }
        a(linkedHashMap, "collections/Iterable", "java/lang/Iterable");
        a(linkedHashMap, "collections/MutableIterable", "java/lang/Iterable");
        a(linkedHashMap, "collections/Map.Entry", "java/util/Map$Entry");
        a(linkedHashMap, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i18 = 0; i18 < 23; i18++) {
            StringBuilder sb7 = new StringBuilder();
            String str4 = f346660a;
            sb7.append(str4);
            sb7.append("/jvm/functions/Function");
            sb7.append(i18);
            a(linkedHashMap, "Function" + i18, sb7.toString());
            a(linkedHashMap, "reflect/KFunction" + i18, str4 + "/reflect/KFunction");
        }
        for (String str5 : c0.i("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            a(linkedHashMap, str5 + ".Companion", f346660a + "/jvm/internal/" + str5 + "CompanionObject");
        }
        f346661b = linkedHashMap;
    }

    public static final void a(Map map, String str, String str2) {
        map.put(f346660a + '/' + str, "L" + str2 + ';');
    }

    public static final String b(String classId) {
        o.g(classId, "classId");
        String str = (String) ((LinkedHashMap) f346661b).get(classId);
        if (str != null) {
            return str;
        }
        return "L" + i0.s(classId, '.', '$', false, 4, null) + ';';
    }
}
