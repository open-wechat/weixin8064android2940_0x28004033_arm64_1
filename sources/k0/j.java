package k0;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes12.dex */
public class j extends MenuInflater {

    /* renamed from: e */
    public static final Class[] f285308e;

    /* renamed from: f */
    public static final Class[] f285309f;

    /* renamed from: a */
    public final Object[] f285310a;

    /* renamed from: b */
    public final Object[] f285311b;

    /* renamed from: c */
    public final Context f285312c;

    /* renamed from: d */
    public Object f285313d;

    static {
        Class[] clsArr = {Context.class};
        f285308e = clsArr;
        f285309f = clsArr;
    }

    public j(Context context) {
        super(context);
        this.f285312c = context;
        Object[] objArr = {context};
        this.f285310a = objArr;
        this.f285311b = objArr;
    }

    public final Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0036, code lost:
    
        r9 = false;
        r10 = false;
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x003a, code lost:
    
        if (r9 != false) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x003c, code lost:
    
        if (r3 == 1) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x003e, code lost:
    
        r12 = r2.f285282a;
        r9 = r9;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0045, code lost:
    
        if (r3 == r4) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0047, code lost:
    
        if (r3 == 3) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x004b, code lost:
    
        r3 = r17.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x004f, code lost:
    
        if (r10 == false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0055, code lost:
    
        if (r3.equals(r11) == false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0057, code lost:
    
        r10 = false;
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0062, code lost:
    
        if (r3.equals("group") == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0064, code lost:
    
        r2.f285283b = 0;
        r2.f285284c = 0;
        r2.f285285d = 0;
        r2.f285286e = 0;
        r2.f285287f = true;
        r2.f285288g = true;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0076, code lost:
    
        if (r3.equals("item") == false) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0078, code lost:
    
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x007a, code lost:
    
        if (r2.f285289h != false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x007c, code lost:
    
        r3 = r2.f285307z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x007e, code lost:
    
        if (r3 == null) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0088, code lost:
    
        if (((l0.v) r3).f294989c.hasSubMenu() == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x008a, code lost:
    
        r2.f285289h = true;
        r2.a(r12.addSubMenu(r2.f285283b, r2.f285290i, r2.f285291j, r2.f285292k).getItem());
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x00a0, code lost:
    
        r2.f285289h = true;
        r2.a(r12.add(r2.f285283b, r2.f285290i, r2.f285291j, r2.f285292k));
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x00b2, code lost:
    
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x00b6, code lost:
    
        if (r3.equals("menu") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x00b8, code lost:
    
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x00ba, code lost:
    
        if (r10 == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x00bd, code lost:
    
        r3 = r17.getName();
        r14 = r3.equals("group");
        r8 = r2.E;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x00c8, code lost:
    
        if (r14 == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x00ca, code lost:
    
        r3 = r8.f285312c.obtainStyledAttributes(r18, g0.a.f234471q);
        r2.f285283b = r3.getResourceId(1, 0);
        r2.f285284c = r3.getInt(3, 0);
        r2.f285285d = r3.getInt(4, 0);
        r2.f285286e = r3.getInt(5, 0);
        r2.f285287f = r3.getBoolean(2, true);
        r2.f285288g = r3.getBoolean(0, true);
        r3.recycle();
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0104, code lost:
    
        if (r3.equals("item") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0106, code lost:
    
        r3 = r8.f285312c.obtainStyledAttributes(r18, g0.a.f234472r);
        r2.f285290i = r3.getResourceId(2, 0);
        r2.f285291j = (r3.getInt(5, r2.f285284c) & (-65536)) | (r3.getInt(6, r2.f285285d) & 65535);
        r2.f285292k = r3.getText(7);
        r2.f285293l = r3.getText(8);
        r2.f285294m = r3.getResourceId(0, 0);
        r12 = r3.getString(9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0148, code lost:
    
        if (r12 != null) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x014a, code lost:
    
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x014c, code lost:
    
        r12 = r12.charAt(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0150, code lost:
    
        r2.f285295n = r12;
        r2.f285296o = r3.getInt(16, 4096);
        r12 = r3.getString(10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0162, code lost:
    
        if (r12 != null) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0164, code lost:
    
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0166, code lost:
    
        r12 = r12.charAt(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x016a, code lost:
    
        r2.f285297p = r12;
        r2.f285298q = r3.getInt(20, 4096);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x017a, code lost:
    
        if (r3.hasValue(11) == false) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x017c, code lost:
    
        r2.f285299r = r3.getBoolean(11, false) ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0183, code lost:
    
        r2.f285299r = r2.f285286e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0187, code lost:
    
        r2.f285300s = r3.getBoolean(3, false);
        r2.f285301t = r3.getBoolean(4, r2.f285287f);
        r2.f285302u = r3.getBoolean(1, r2.f285288g);
        r2.f285303v = r3.getInt(21, -1);
        r2.f285306y = r3.getString(12);
        r2.f285304w = r3.getResourceId(13, 0);
        r2.f285305x = r3.getString(15);
        r4 = r3.getString(14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x01c4, code lost:
    
        if (r4 == null) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x01c6, code lost:
    
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x01c8, code lost:
    
        r13 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x01c9, code lost:
    
        if (r13 == false) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x01cd, code lost:
    
        if (r2.f285304w != 0) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x01d1, code lost:
    
        if (r2.f285305x != null) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x01d3, code lost:
    
        r13 = k0.j.f285309f;
        r14 = r8.f285311b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x01d7, code lost:
    
        r4 = r8.f285312c.getClassLoader().loadClass(r4).getConstructor(r13);
        r4.setAccessible(true);
        r4 = r4.newInstance(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x01ed, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x01f3, code lost:
    
        r2.f285307z = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x023d, code lost:
    
        if (r3.equals("menu") == false) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x023f, code lost:
    
        r2.f285289h = true;
        r3 = r12.addSubMenu(r2.f285283b, r2.f285290i, r2.f285291j, r2.f285292k);
        r2.a(r3.getItem());
        b(r17, r18, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x025a, code lost:
    
        r11 = r3;
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x026c, code lost:
    
        throw new java.lang.RuntimeException("Unexpected end of document");
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x026d, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(org.xmlpull.v1.XmlPullParser r17, android.util.AttributeSet r18, android.view.Menu r19) throws org.xmlpull.v1.XmlPullParserException, java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.InstantiationException, java.io.IOException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 626
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.j.b(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.view.Menu):void");
    }

    @Override // android.view.MenuInflater
    public void inflate(int i16, Menu menu) {
        if (!(menu instanceof z3.a)) {
            super.inflate(i16, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f285312c.getResources().getLayout(i16);
                    b(layout, Xml.asAttributeSet(layout), menu);
                    layout.close();
                } catch (IOException e16) {
                    throw new InflateException("Error inflating menu XML", e16);
                }
            } catch (XmlPullParserException e17) {
                throw new InflateException("Error inflating menu XML", e17);
            }
        } catch (Throwable th6) {
            if (layout != null) {
                layout.close();
            }
            throw th6;
        }
    }
}
