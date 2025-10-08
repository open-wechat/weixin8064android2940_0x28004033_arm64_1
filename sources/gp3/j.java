package gp3;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import oh5.f0;
import org.json.JSONObject;
import ph5.c1;
import ph5.h0;
import ph5.q0;
import ph5.u0;
import ph5.w0;
import ph5.y;
import wk5.n0;

/* loaded from: classes14.dex */
public class j extends k implements q, l {
    private boolean __lazy;
    private q __parentVisitor;
    private n __parser;
    private boolean __useLruCache;
    private String __serialName = "";
    private String __xmlPrefixTag = "";
    private boolean __trim = true;
    private boolean __firstEnter = true;
    private Map<String, Integer> __nameMap = q0.f327432d;
    private List<String> __lastName = new ArrayList();

    public static final void access$tryPauseLazyParse(j jVar, int i16) {
        n nVar;
        Integer num;
        if (!jVar.__lazy || (nVar = jVar.__parser) == null || (num = nVar.f255163c) == null || num.intValue() != i16) {
            return;
        }
        nVar.f255162b = true;
    }

    @Override // com.tencent.mm.protobuf.e
    public int appendAttrs(com.tencent.mm.protobuf.j[] attrs) {
        kotlin.jvm.internal.o.g(attrs, "attrs");
        int iAppendAttrs = super.appendAttrs(attrs);
        com.tencent.mm.protobuf.i[] iVarArr = get__fields();
        ArrayList arrayList = new ArrayList(iVarArr.length);
        int length = iVarArr.length;
        int i16 = 0;
        int i17 = 0;
        while (i16 < length) {
            arrayList.add(new oh5.l(iVarArr[i16].f181697a.f181700b, Integer.valueOf(i17)));
            i16++;
            i17++;
        }
        this.__nameMap = c1.o(arrayList);
        return iAppendAttrs;
    }

    public void cloneFrom(l other) {
        kotlin.jvm.internal.o.g(other, "other");
        if (!(other instanceof j)) {
            fromJson(other.toJson());
            return;
        }
        com.tencent.mm.protobuf.i[] iVarArr = ((j) other).get__fields();
        Object[] objArrCopyOf = Arrays.copyOf(iVarArr, iVarArr.length);
        kotlin.jvm.internal.o.f(objArrCopyOf, "copyOf(...)");
        int length = objArrCopyOf.length;
        int i16 = 0;
        int i17 = 0;
        while (i16 < length) {
            int i18 = i17 + 1;
            com.tencent.mm.protobuf.i iVar = (com.tencent.mm.protobuf.i) objArrCopyOf[i16];
            if (get__fields().length <= i17 || !kotlin.jvm.internal.o.b(get__fields()[i17].f181697a.f181700b, iVar.f181697a.f181700b)) {
                Integer num = this.__nameMap.get(iVar.f181697a.f181700b);
                if (num != null && num.intValue() >= 0 && num.intValue() < get__fields().length) {
                    get__fields()[num.intValue()].f181698b = iVar.f181698b;
                }
            } else {
                get__fields()[i17].f181698b = iVar.f181698b;
            }
            i16++;
            i17 = i18;
        }
    }

    public final Object d(String str, int i16) throws Exception {
        if (i16 == 1) {
            return str;
        }
        if (i16 == 2) {
            return toSerializeInt(str, null);
        }
        if (i16 == 3) {
            return toSerializeLong(str, null);
        }
        if (i16 == 4) {
            return toSerializeDouble(str, null);
        }
        if (i16 == 5) {
            return toSerializeFloat(str, null);
        }
        if (i16 == 7) {
            return toSerializeBoolean(str, null);
        }
        throw new Exception("Unknown primary data type " + str);
    }

    public final void e(String str, String str2) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Map<String, String> mapA;
        boolean zContainsKey;
        boolean zContainsKey2;
        String str3 = str + "_" + str2;
        String xmlParserRootTag = getXmlParserRootTag(this.__serialName, str2);
        if (this.__useLruCache) {
            ra4.g gVar = ra4.g.f343843a;
            m mVarC = gVar.c();
            synchronized (mVarC) {
                zContainsKey2 = mVarC.f255157a.containsKey(str3);
            }
            if (zContainsKey2) {
                Object objA = gVar.c().a(str3);
                if (objA instanceof Map) {
                    mapA = (Map) objA;
                } else {
                    gVar.c().c(str3);
                    mapA = p.a(str, xmlParserRootTag);
                }
            } else {
                mapA = p.a(str, xmlParserRootTag);
            }
        } else {
            mapA = p.a(str, xmlParserRootTag);
        }
        if (mapA != null) {
            fromXmlMap(mapA, str2);
            if (this.__useLruCache) {
                ra4.g gVar2 = ra4.g.f343843a;
                m mVarC2 = gVar2.c();
                synchronized (mVarC2) {
                    zContainsKey = mVarC2.f255157a.containsKey(str3);
                }
                if (zContainsKey) {
                    return;
                }
                gVar2.c().b(str3, mapA);
            }
        }
    }

    @Override // gp3.q
    public q enterParent(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        if (this.__firstEnter) {
            this.__firstEnter = false;
            return this;
        }
        Integer num = this.__nameMap.get(name);
        if (num == null || num.intValue() < 0 || num.intValue() >= get__fields().length) {
            this.__lastName.add(name);
            this.__includeUnKnownField = true;
            return this;
        }
        com.tencent.mm.protobuf.i iVar = get__fields()[num.intValue()];
        com.tencent.mm.protobuf.j jVar = iVar.f181697a;
        int i16 = jVar.f181702d;
        com.tencent.mm.protobuf.j jVar2 = iVar.f181697a;
        if (i16 != 8) {
            if (!jVar.f181701c) {
                this.__lastName.add(name);
                return this;
            }
            touchList(num.intValue());
            String itemTagName = jVar2.f181706h;
            kotlin.jvm.internal.o.f(itemTagName, "itemTagName");
            return new za4.a(this, itemTagName, new d(this, num, iVar), new e(this, num));
        }
        if (jVar.f181701c) {
            touchList(num.intValue());
            String itemTagName2 = jVar2.f181706h;
            kotlin.jvm.internal.o.f(itemTagName2, "itemTagName");
            return new za4.b(this, itemTagName2, new b(iVar, this, num), new c(this, num));
        }
        Class cls = jVar.f181703e;
        kotlin.jvm.internal.o.d(cls);
        j jVar3 = (j) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        jVar3.__parentVisitor = this;
        jVar3.__firstEnter = false;
        jVar3.__lazy = this.__lazy;
        jVar3.__parser = this.__parser;
        i(num.intValue(), iVar, jVar3);
        return jVar3;
    }

    public boolean existTag(String tagName) {
        kotlin.jvm.internal.o.g(tagName, "tagName");
        return this.__nameMap.containsKey(tagName);
    }

    @Override // gp3.q
    public q exitParent(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        if (this.__lastName.isEmpty()) {
            return this.__parentVisitor;
        }
        h0.C(this.__lastName);
        return this;
    }

    public final void f(Map map, String str, String str2) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Constructor declaredConstructor;
        String str3;
        StringBuilder sb6;
        if (!n0.K(str2)) {
            str = str2 + "." + str;
        }
        com.tencent.mm.protobuf.i[] iVarArr = get__fields();
        int length = iVarArr.length;
        int i16 = 0;
        int i17 = 0;
        while (i16 < length) {
            com.tencent.mm.protobuf.i iVar = iVarArr[i16];
            int i18 = i17 + 1;
            com.tencent.mm.protobuf.j jVar = iVar.f181697a;
            Object objNewInstance = null;
            if (jVar.f181701c) {
                Class cls = jVar.f181703e;
                String str4 = str + "." + jVar.f181700b;
                if (cls == null) {
                    Class<?> clsPrimaryPbFieldToClazz = primaryPbFieldToClazz(jVar.f181702d);
                    if (clsPrimaryPbFieldToClazz != null) {
                        String itemTagName = jVar.f181706h;
                        kotlin.jvm.internal.o.f(itemTagName, "itemTagName");
                        LinkedList linkedListG = g(clsPrimaryPbFieldToClazz, map, str4, itemTagName);
                        if (!linkedListG.isEmpty()) {
                            getList(i17).addAll(linkedListG);
                        }
                        objNewInstance = f0.f319900a;
                    }
                    if (objNewInstance == null) {
                        di5.l lVar = ra4.d.f343838a;
                        ra4.d.f343839b.invoke(new ra4.a(new f(iVar, map)));
                    }
                } else {
                    String itemTagName2 = jVar.f181706h;
                    kotlin.jvm.internal.o.f(itemTagName2, "itemTagName");
                    LinkedList linkedListG2 = g(cls, map, str4, itemTagName2);
                    if (!linkedListG2.isEmpty()) {
                        getList(i17).addAll(linkedListG2);
                    }
                }
            } else if (jVar.f181703e == null) {
                if (jVar.f181705g) {
                    str3 = jVar.f181700b;
                    sb6 = new StringBuilder(".");
                    sb6.append(str);
                    sb6.append(".$");
                } else {
                    str3 = jVar.f181700b;
                    sb6 = new StringBuilder(".");
                    sb6.append(str);
                    sb6.append(".");
                }
                sb6.append(str3);
                String str5 = (String) map.get(sb6.toString());
                if (str5 != null) {
                    j(i17, str5);
                }
            } else {
                if (map.containsKey("." + str + "." + jVar.f181700b)) {
                    Class cls2 = jVar.f181703e;
                    if (cls2 != null && (declaredConstructor = cls2.getDeclaredConstructor(new Class[0])) != null) {
                        objNewInstance = declaredConstructor.newInstance(new Object[0]);
                    }
                    if (objNewInstance instanceof j) {
                        String name = jVar.f181700b;
                        kotlin.jvm.internal.o.f(name, "name");
                        ((j) objNewInstance).f(map, name, str);
                        i(i17, iVar, objNewInstance);
                    } else {
                        di5.l lVar2 = ra4.d.f343838a;
                        ra4.d.f343839b.invoke(new ra4.a(new g(iVar, map)));
                    }
                }
            }
            i16++;
            i17 = i18;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void fromJsonStr(String jsonStr) {
        JSONObject jSONObject;
        boolean zContainsKey;
        kotlin.jvm.internal.o.g(jsonStr, "jsonStr");
        if (this.__useLruCache) {
            ra4.g gVar = ra4.g.f343843a;
            m mVarB = gVar.b();
            synchronized (mVarB) {
                zContainsKey = mVarB.f255157a.containsKey(jsonStr);
            }
            if (zContainsKey) {
                com.tencent.mm.protobuf.i[] iVarArr = (com.tencent.mm.protobuf.i[]) gVar.b().a(jsonStr);
                jSONObject = iVarArr instanceof JSONObject ? (JSONObject) iVarArr : new JSONObject(jsonStr);
            } else {
                jSONObject = new JSONObject(jsonStr);
            }
        } else {
            jSONObject = new JSONObject(jsonStr);
        }
        fromJson(jSONObject);
    }

    public void fromXml(String xml, String xmlPrefixTag, boolean z16) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        String strSubstring;
        boolean zContainsKey;
        com.tencent.mm.protobuf.i[] iVarArr;
        kotlin.jvm.internal.o.g(xml, "xml");
        kotlin.jvm.internal.o.g(xmlPrefixTag, "xmlPrefixTag");
        if (ra4.d.f343840c) {
            e(xml, xmlPrefixTag);
            return;
        }
        try {
            this.__lazy = z16;
            String xmlParserRootTag = getXmlParserRootTag(this.__serialName, xmlPrefixTag);
            String str = xml + "_" + xmlParserRootTag;
            if (this.__useLruCache) {
                ra4.g gVar = ra4.g.f343843a;
                m mVarB = gVar.b();
                synchronized (mVarB) {
                    zContainsKey = mVarB.f255157a.containsKey(str);
                }
                if (zContainsKey) {
                    com.tencent.mm.protobuf.i[] iVarArr2 = (com.tencent.mm.protobuf.i[]) gVar.b().a(str);
                    if (iVarArr2 != null) {
                        Object[] objArrCopyOf = Arrays.copyOf(iVarArr2, iVarArr2.length);
                        kotlin.jvm.internal.o.f(objArrCopyOf, "copyOf(...)");
                        iVarArr = (com.tencent.mm.protobuf.i[]) objArrCopyOf;
                    } else {
                        iVarArr = null;
                    }
                    if (iVarArr != null && get__fields().length == iVarArr.length) {
                        set__fields(iVarArr);
                        return;
                    }
                    gVar.b().c(str);
                }
            }
            int I = n0.I(xml, "<" + xmlParserRootTag, 0, false, 6, null);
            if (I < 0) {
                return;
            }
            if (I > 0) {
                strSubstring = xml.substring(I);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            } else {
                strSubstring = xml;
            }
            this.__firstEnter = true;
            n nVar = new n(strSubstring, this);
            this.__parser = nVar;
            if (this.__lazy) {
                return;
            }
            nVar.b(null);
            if (this.__useLruCache) {
                m mVarB2 = ra4.g.f343843a.b();
                com.tencent.mm.protobuf.i[] iVarArr3 = get__fields();
                Object[] objArrCopyOf2 = Arrays.copyOf(iVarArr3, iVarArr3.length);
                kotlin.jvm.internal.o.f(objArrCopyOf2, "copyOf(...)");
                mVarB2.b(str, objArrCopyOf2);
            }
        } catch (Exception e16) {
            di5.l lVar = ra4.d.f343838a;
            ra4.d.f343839b.invoke(new ra4.a(new h(e16)));
            e(xml, xmlPrefixTag);
        }
    }

    public void fromXmlMap(Map<String, String> xmlValueMap) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(xmlValueMap, "xmlValueMap");
        fromXmlMap(xmlValueMap, this.__xmlPrefixTag);
    }

    public final LinkedList g(Class cls, Map map, String str, String str2) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        StringBuilder sb6;
        LinkedList linkedList = new LinkedList();
        int i16 = 0;
        while (true) {
            if (isPrimaryClassType(cls)) {
                String str3 = n0.K(str2) ? "item" : str2;
                if (i16 == 0) {
                    sb6 = new StringBuilder(".");
                    sb6.append(str);
                    sb6.append(".");
                    sb6.append(str3);
                } else {
                    sb6 = new StringBuilder(".");
                    sb6.append(str);
                    sb6.append(".");
                    sb6.append(str3);
                    sb6.append(i16);
                }
                String string = sb6.toString();
                if (!map.containsKey(string)) {
                    break;
                }
                String str4 = (String) map.get(string);
                if (str4 != null) {
                    if (kotlin.jvm.internal.o.b(cls, Integer.TYPE)) {
                        linkedList.add(toSerializeInt(str4, 0));
                    } else if (kotlin.jvm.internal.o.b(cls, Short.TYPE)) {
                        linkedList.add(toSerializeShort(str4, (short) 0));
                    } else if (kotlin.jvm.internal.o.b(cls, Long.TYPE)) {
                        linkedList.add(toSerializeLong(str4, 0L));
                    } else if (kotlin.jvm.internal.o.b(cls, Double.TYPE)) {
                        linkedList.add(toSerializeDouble(str4, Double.valueOf(0.0d)));
                    } else if (kotlin.jvm.internal.o.b(cls, Float.TYPE)) {
                        linkedList.add(toSerializeFloat(str4, Float.valueOf(0.0f)));
                    } else if (kotlin.jvm.internal.o.b(cls, Boolean.TYPE)) {
                        linkedList.add(toSerializeBoolean(str4, Boolean.FALSE));
                    } else if (kotlin.jvm.internal.o.b(cls, String.class)) {
                        linkedList.add(toSerializeString(str4, ""));
                    }
                }
                i16++;
            } else {
                Object objNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                kotlin.jvm.internal.o.e(objNewInstance, "null cannot be cast to non-null type com.tencent.mm.plugin.serialize.BaseSerializeClass");
                j jVar = (j) objNewInstance;
                String str5 = n0.K(str2) ? jVar.__serialName : str2;
                if (i16 != 0) {
                    str5 = str5 + i16;
                }
                if (!map.containsKey("." + str + "." + str5)) {
                    break;
                }
                jVar.f(map, str5, str);
                linkedList.add(jVar);
                i16++;
            }
        }
        return linkedList;
    }

    @Override // com.tencent.mm.protobuf.e
    public Object getOrDefault(int i16) {
        n nVar;
        if (this.__lazy && this.__parser != null && !hasSet(i16) && (nVar = this.__parser) != null) {
            nVar.b(Integer.valueOf(i16));
        }
        return super.getOrDefault(i16);
    }

    public Object getTagValue(String tagName) {
        kotlin.jvm.internal.o.g(tagName, "tagName");
        Integer num = this.__nameMap.get(tagName);
        if (num != null) {
            return getOrDefault(num.intValue());
        }
        return null;
    }

    public final q get__parentVisitor() {
        return this.__parentVisitor;
    }

    public final String get__serialName() {
        return this.__serialName;
    }

    public final boolean get__trim() {
        return this.__trim;
    }

    public final boolean get__useLruCache() {
        return this.__useLruCache;
    }

    public final String get__xmlPrefixTag() {
        return this.__xmlPrefixTag;
    }

    public final void i(int i16, com.tencent.mm.protobuf.i iVar, Object obj) {
        n nVar;
        Integer num;
        if (iVar.f181697a.f181701c) {
            addElement(i16, obj);
            return;
        }
        if (hasSet(i16)) {
            return;
        }
        set(i16, obj);
        if (!this.__lazy || (nVar = this.__parser) == null || (num = nVar.f255163c) == null || num.intValue() != i16) {
            return;
        }
        nVar.f255162b = true;
    }

    public final void j(int i16, String str) {
        com.tencent.mm.protobuf.i iVar = get__fields()[i16];
        i(i16, iVar, d(str, iVar.f181697a.f181702d));
    }

    public final void set__parentVisitor(q qVar) {
        this.__parentVisitor = qVar;
    }

    public final void set__serialName(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.__serialName = str;
    }

    public final void set__trim(boolean z16) {
        this.__trim = z16;
    }

    public final void set__useLruCache(boolean z16) {
        this.__useLruCache = z16;
    }

    public final void set__xmlPrefixTag(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.__xmlPrefixTag = str;
    }

    @Override // gp3.l
    public JSONObject toJson() {
        return toJson(this.__trim);
    }

    public String toXml(boolean z16, String xmlPrefixTag) {
        kotlin.jvm.internal.o.g(xmlPrefixTag, "xmlPrefixTag");
        return toXml(z16, this.__serialName, xmlPrefixTag);
    }

    @Override // gp3.q
    public void writeAttr(String key, String value) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        Integer num = this.__nameMap.get(key);
        if (num == null || num.intValue() < 0 || num.intValue() >= get__fields().length || !get__fields()[num.intValue()].f181697a.f181705g) {
            this.__includeUnKnownField = true;
        } else {
            j(num.intValue(), value);
        }
    }

    @Override // gp3.q
    public void writeText(String text) {
        kotlin.jvm.internal.o.g(text, "text");
        if (this.__lastName.isEmpty()) {
            ra4.d.f343838a.invoke(i.f255156d);
            return;
        }
        Integer num = this.__nameMap.get((String) ph5.n0.g0(this.__lastName));
        if (num == null || num.intValue() < 0 || num.intValue() >= get__fields().length || get__fields()[num.intValue()].f181697a.f181705g) {
            this.__includeUnKnownField = true;
        } else {
            j(num.intValue(), text);
        }
    }

    public void fromXmlMap(Map<String, String> xmlValueMap, String xmlPrefixTag) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(xmlValueMap, "xmlValueMap");
        kotlin.jvm.internal.o.g(xmlPrefixTag, "xmlPrefixTag");
        f(xmlValueMap, this.__serialName, xmlPrefixTag);
    }

    @Override // com.tencent.mm.protobuf.e, com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        return super.toJSON();
    }

    public JSONObject toJson(boolean z16) {
        JSONObject jSONObject = new JSONObject();
        com.tencent.mm.protobuf.i[] iVarArr = get__fields();
        int length = iVarArr.length;
        int i16 = 0;
        int i17 = 0;
        while (i16 < length) {
            String name = iVarArr[i16].f181697a.f181700b;
            kotlin.jvm.internal.o.f(name, "name");
            putJSONObjectFromValue(jSONObject, name, getOrDefault(i17), z16);
            i16++;
            i17++;
        }
        return jSONObject;
    }

    public final String toXml(boolean z16, String tagName, String xmlPrefixTag) {
        kotlin.jvm.internal.o.g(tagName, "tagName");
        kotlin.jvm.internal.o.g(xmlPrefixTag, "xmlPrefixTag");
        StringBuilder sb6 = new StringBuilder();
        sb6.append("<".concat(tagName));
        com.tencent.mm.protobuf.i[] iVarArr = get__fields();
        kotlin.jvm.internal.o.g(iVarArr, "<this>");
        y yVar = new y(iVarArr);
        ArrayList arrayList = new ArrayList();
        w0 w0Var = new w0((Iterator) yVar.invoke());
        while (w0Var.hasNext()) {
            Object next = w0Var.next();
            if (((com.tencent.mm.protobuf.i) ((u0) next).f327447b).f181697a.f181705g) {
                arrayList.add(next);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            u0 u0Var = (u0) it.next();
            int i16 = u0Var.f327446a;
            com.tencent.mm.protobuf.i iVar = (com.tencent.mm.protobuf.i) u0Var.f327447b;
            Object orDefault = getOrDefault(i16);
            if (orDefault != null) {
                String name = iVar.f181697a.f181700b;
                kotlin.jvm.internal.o.f(name, "name");
                putXmlStrFromAttribute(sb6, name, orDefault, z16);
            }
        }
        sb6.append(">");
        ArrayList arrayList2 = new ArrayList();
        w0 w0Var2 = new w0((Iterator) yVar.invoke());
        while (w0Var2.hasNext()) {
            Object next2 = w0Var2.next();
            if (!((com.tencent.mm.protobuf.i) ((u0) next2).f327447b).f181697a.f181705g) {
                arrayList2.add(next2);
            }
        }
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            u0 u0Var2 = (u0) it5.next();
            int i17 = u0Var2.f327446a;
            com.tencent.mm.protobuf.i iVar2 = (com.tencent.mm.protobuf.i) u0Var2.f327447b;
            Object orDefault2 = getOrDefault(i17);
            if (orDefault2 != null) {
                String name2 = iVar2.f181697a.f181700b;
                kotlin.jvm.internal.o.f(name2, "name");
                String itemTagName = iVar2.f181697a.f181706h;
                kotlin.jvm.internal.o.f(itemTagName, "itemTagName");
                putXmlStrFromValue(sb6, name2, itemTagName, orDefault2, z16);
            }
        }
        sb6.append("</" + tagName + ">");
        putXmlStrPrefixTag(sb6, xmlPrefixTag);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public void fromXml(String xml, String xmlPrefixTag) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(xml, "xml");
        kotlin.jvm.internal.o.g(xmlPrefixTag, "xmlPrefixTag");
        fromXml(xml, xmlPrefixTag, false);
    }

    public void fromXml(String xml, boolean z16) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(xml, "xml");
        fromXml(xml, this.__xmlPrefixTag, z16);
    }

    public void fromXml(String xml) {
        kotlin.jvm.internal.o.g(xml, "xml");
        fromXml(xml, this.__xmlPrefixTag, false);
    }

    public String toXml() {
        return toXml(this.__trim, this.__serialName, this.__xmlPrefixTag);
    }

    public String toXml(boolean z16) {
        return toXml(z16, this.__serialName, this.__xmlPrefixTag);
    }
}
