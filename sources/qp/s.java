package qp;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.emoji.decode.MMGIFJNIFactory;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.smiley.z1;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f338669d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f338670e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f338671f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338672g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(String str, String str2, long j16, EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338669d = str;
        this.f338670e = str2;
        this.f338671f = j16;
        this.f338672g = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String str;
        Iterator it;
        int iIntValue;
        StringBuilder sb6 = new StringBuilder();
        String str2 = this.f338669d;
        sb6.append(str2);
        sb6.append("FileContent");
        String string = sb6.toString();
        w6.h(string);
        w6.h(str2);
        w6.e(string);
        w6.e(str2);
        int i16 = 0;
        Iterable iterableT = w6.t(this.f338670e, false);
        com.tencent.mm.smiley.f0 f0Var = new com.tencent.mm.smiley.f0();
        LinkedList linkedList = f0Var.f182764d;
        LinkedList linkedList2 = f0Var.f182765e;
        LinkedList linkedList3 = f0Var.f182766f;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z16 = com.tencent.mm.smiley.p0.f182848d;
        LinkedList<z1> softbankEmojiItems = com.tencent.mm.smiley.k0.f182819a.f182853a.f182765e;
        kotlin.jvm.internal.o.f(softbankEmojiItems, "softbankEmojiItems");
        for (z1 z1Var : softbankEmojiItems) {
            boolean z17 = com.tencent.mm.smiley.p0.f182848d;
            LinkedList linkedList4 = ((com.tencent.mm.smiley.c) com.tencent.mm.smiley.k0.f182819a.f182853a.f182764d.get(z1Var.f182935e)).f182742d;
            Object obj = linkedList4.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            String hexString = Integer.toHexString(((Number) obj).intValue());
            if (linkedList4.size() >= 2) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(hexString);
                sb7.append('-');
                Object obj2 = linkedList4.get(1);
                kotlin.jvm.internal.o.f(obj2, "get(...)");
                sb7.append(Integer.toHexString(((Number) obj2).intValue()));
                hexString = sb7.toString();
            }
            kotlin.jvm.internal.o.d(hexString);
            String hexString2 = Integer.toHexString(z1Var.f182934d);
            kotlin.jvm.internal.o.f(hexString2, "toHexString(...)");
            linkedHashMap.put(hexString, hexString2);
            i16 = 0;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        boolean z18 = com.tencent.mm.smiley.p0.f182848d;
        LinkedList nameIdxEmojiItems = com.tencent.mm.smiley.k0.f182819a.f182853a.f182766f;
        kotlin.jvm.internal.o.f(nameIdxEmojiItems, "nameIdxEmojiItems");
        Iterator it5 = nameIdxEmojiItems.iterator();
        while (it5.hasNext()) {
            com.tencent.mm.smiley.e1 e1Var = (com.tencent.mm.smiley.e1) it5.next();
            boolean z19 = com.tencent.mm.smiley.p0.f182848d;
            LinkedList linkedList5 = ((com.tencent.mm.smiley.c) com.tencent.mm.smiley.k0.f182819a.f182853a.f182764d.get(e1Var.f182761e)).f182742d;
            Object obj3 = linkedList5.get(0);
            kotlin.jvm.internal.o.f(obj3, "get(...)");
            String hexString3 = Integer.toHexString(((Number) obj3).intValue());
            Iterator it6 = it5;
            if (linkedList5.size() >= 2) {
                StringBuilder sb8 = new StringBuilder();
                sb8.append(hexString3);
                sb8.append('-');
                Object obj4 = linkedList5.get(1);
                kotlin.jvm.internal.o.f(obj4, "get(...)");
                sb8.append(Integer.toHexString(((Number) obj4).intValue()));
                hexString3 = sb8.toString();
            }
            kotlin.jvm.internal.o.d(hexString3);
            linkedHashMap2.put(hexString3, Integer.valueOf(e1Var.f182760d));
            it5 = it6;
        }
        EmojiDebugUI emojiDebugUI = this.f338672g;
        if (iterableT != null) {
            Iterator it7 = iterableT.iterator();
            int i17 = 0;
            int i18 = 0;
            while (it7.hasNext()) {
                Object next = it7.next();
                int i19 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                x1 x1Var = (x1) next;
                String name = x1Var.f199918b;
                kotlin.jvm.internal.o.f(name, "name");
                boolean zB = kotlin.jvm.internal.o.b(name, "");
                String str3 = x1Var.f199917a;
                if (zB) {
                    str = str2;
                    it = it7;
                    m2.j(emojiDebugUI.e, "skip srcFile index: " + i17, null);
                } else {
                    str = str2;
                    it = it7;
                    w6.a(string, w6.O(str3, 0, -1));
                }
                com.tencent.mm.smiley.c cVar = new com.tencent.mm.smiley.c();
                String str4 = string;
                com.tencent.mm.smiley.f0 f0Var2 = f0Var;
                LinkedList linkedList6 = linkedList;
                Iterator it8 = wk5.n0.a0(wk5.i0.r(wk5.i0.r(name, ".wxam", "", false), ".png", "", false), new char[]{'-'}, false, 0, 6, null).iterator();
                int i26 = 0;
                while (it8.hasNext()) {
                    Object next2 = it8.next();
                    int i27 = i26 + 1;
                    if (i26 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    Iterator it9 = it8;
                    int i28 = Integer.parseInt((String) next2, 16);
                    if (i28 != 65039 || (i26 == 0 && i28 == 65039)) {
                        cVar.f182742d.add(Integer.valueOf(i28));
                    }
                    i26 = i27;
                    it8 = it9;
                }
                com.tencent.mm.smiley.f1 f1Var = new com.tencent.mm.smiley.f1();
                f1Var.f182768e = (int) w6.l(str3);
                f1Var.f182767d = i18;
                m2.j(emojiDebugUI.e, i17 + " , startPos:" + f1Var.f182767d + " , size:" + f1Var.f182768e, null);
                int i29 = f1Var.f182768e;
                i18 += i29;
                Bitmap bitmapDecodeThumb = MMGIFJNIFactory.INSTANCE.decodeThumb(w6.O(str3, 0, i29));
                if (bitmapDecodeThumb != null) {
                    bitmapDecodeThumb.setDensity(240);
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(a3.f181960a.getResources(), bitmapDecodeThumb);
                    f1Var.f182769f = bitmapDrawable.getIntrinsicWidth();
                    f1Var.f182770g = bitmapDrawable.getIntrinsicHeight();
                }
                cVar.f182743e = f1Var;
                String strR = wk5.i0.r(wk5.i0.r(wk5.i0.r(name, ".wxam", "", false), ".png", "", false), "-fe0f", "", false);
                if (linkedHashMap.containsKey(strR)) {
                    z1 z1Var2 = new z1();
                    String str5 = (String) linkedHashMap.get(strR);
                    if (str5 != null) {
                        if (str5.length() > 0) {
                            z1Var2.f182935e = i17;
                            z1Var2.f182934d = Integer.parseInt(str5, 16);
                            linkedList2.add(z1Var2);
                        }
                    }
                }
                if (linkedHashMap2.containsKey(strR) && (iIntValue = ((Number) linkedHashMap2.getOrDefault(strR, -1)).intValue()) != -1) {
                    com.tencent.mm.smiley.e1 e1Var2 = new com.tencent.mm.smiley.e1();
                    e1Var2.f182761e = i17;
                    e1Var2.f182760d = iIntValue;
                    linkedList3.add(e1Var2);
                }
                linkedList6.add(cVar);
                linkedList = linkedList6;
                i17 = i19;
                it7 = it;
                str2 = str;
                string = str4;
                f0Var = f0Var2;
            }
        }
        String str6 = string;
        String str7 = str2;
        com.tencent.mm.smiley.f0 f0Var3 = f0Var;
        byte[] byteArray = f0Var3.toByteArray();
        long jCurrentTimeMillis = this.f338671f;
        if (jCurrentTimeMillis == -1) {
            jCurrentTimeMillis = System.currentTimeMillis() * 1000;
        }
        OutputStream outputStreamL = w6.L(str7, false);
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(outputStreamL);
            try {
                dataOutputStream.writeInt(1);
                dataOutputStream.writeLong(jCurrentTimeMillis);
                dataOutputStream.writeInt(byteArray.length);
                dataOutputStream.write(byteArray);
                dataOutputStream.write(w6.O(str6, 0, -1));
                ai5.b.a(dataOutputStream, null);
                ai5.b.a(outputStreamL, null);
                m2.j(emojiDebugUI.e, "new emoji:emojiVersion=" + jCurrentTimeMillis + " ,result emojiItems.size=" + f0Var3.f182764d.size() + ", softbankItems.size=" + f0Var3.f182765e.size() + ", nameIdxEmojiItems.size=" + f0Var3.f182766f.size(), null);
                ah0.v.V(new r(emojiDebugUI));
                return oh5.f0.f319900a;
            } finally {
            }
        } finally {
        }
    }
}
