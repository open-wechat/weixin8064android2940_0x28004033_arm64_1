package qa2;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.hilive.mediasdk.SdkInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;
import ph5.c0;
import ph5.d0;
import wk5.g0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a */
    public static final r f334077a = new r();

    public final LinkedList a(Point windowSize, LinkedList tempList, LinkedHashMap rectMap) {
        kotlin.jvm.internal.o.g(windowSize, "windowSize");
        kotlin.jvm.internal.o.g(tempList, "tempList");
        kotlin.jvm.internal.o.g(rectMap, "rectMap");
        int i16 = windowSize.x;
        int i17 = windowSize.y;
        ArrayList arrayList = new ArrayList(d0.q(tempList, 10));
        Iterator it = tempList.iterator();
        while (it.hasNext()) {
            l92.a aVar = (l92.a) it.next();
            l92.a aVar2 = new l92.a(aVar.f296806a, aVar.f296807b.a());
            l92.h hVar = aVar2.f296807b;
            if (!(hVar.f13004c == 1.0f)) {
                if (!(hVar.f13005d == 1.0f)) {
                    float f16 = i16;
                    hVar.f13002a = (((Rect) rectMap.get(aVar2.b())) != null ? r4.left : 0.0f) / f16;
                    float f17 = i17;
                    aVar2.f296807b.f13003b = (((Rect) rectMap.get(aVar2.b())) != null ? r4.top : 0.0f) / f17;
                    aVar2.f296807b.f13004c = (((Rect) rectMap.get(aVar2.b())) != null ? r4.width() : 0.0f) / f16;
                    aVar2.f296807b.f13005d = (((Rect) rectMap.get(aVar2.b())) != null ? r4.height() : 0.0f) / f17;
                }
            }
            arrayList.add(aVar2);
        }
        return new LinkedList(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:693:0x0567  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(java.lang.String r45, org.json.JSONObject r46, l92.d r47) {
        /*
            Method dump skipped, instructions count: 1603
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qa2.r.b(java.lang.String, org.json.JSONObject, l92.d):boolean");
    }

    public final LinkedHashMap c(String anchorUid, Point windowSize, LinkedList linkedList, float f16, l renderMode) {
        LinkedHashMap linkedHashMap;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        kotlin.jvm.internal.o.g(anchorUid, "anchorUid");
        kotlin.jvm.internal.o.g(windowSize, "windowSize");
        kotlin.jvm.internal.o.g(renderMode, "renderMode");
        int iOrdinal = renderMode.ordinal();
        String str9 = " topOffestMargin: ";
        String str10 = " realVideoHeight:";
        String str11 = "FinderLiveMicRatioUtil";
        String str12 = " videoRate:";
        if (iOrdinal == 1 || iOrdinal == 2) {
            String str13 = " videoRate:";
            String str14 = " topOffestMargin: ";
            boolean z16 = renderMode == l.f334075f;
            linkedHashMap = new LinkedHashMap();
            int i16 = windowSize.x;
            int i17 = windowSize.y;
            float f17 = i16;
            int i18 = (int) (f17 / f16);
            int iH = z16 ? nk.h(a3.f181960a) : (i17 - i18) / 2;
            if ((linkedList != null ? linkedList.size() : 0) > 0) {
                if (linkedList != null) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        l92.a aVar = (l92.a) it.next();
                        l92.h hVar = aVar.f296807b;
                        float f18 = hVar.f13002a;
                        Iterator it5 = it;
                        float f19 = hVar.f13003b;
                        String str15 = str14;
                        float f26 = i18;
                        linkedHashMap.put(aVar.b(), new Rect((int) (f18 * f17), ((int) (f19 * f26)) + iH, (int) ((f18 + hVar.f13004c) * f17), ((int) ((f19 + hVar.f13005d) * f26)) + iH));
                        it = it5;
                        str11 = str11;
                        str13 = str13;
                        str14 = str15;
                        str10 = str10;
                    }
                }
                str = str14;
                str2 = str13;
                str3 = str10;
                str4 = str11;
            } else {
                str = str14;
                str2 = str13;
                str3 = " realVideoHeight:";
                str4 = "FinderLiveMicRatioUtil";
                linkedHashMap.put(anchorUid, new Rect(0, 0, i16, i18));
            }
            m2.j(str4, "genMicFocusRectMapForScreenShare windowWidth:" + i16 + " windowHeight:" + i17 + str3 + i18 + str + iH + str2 + f16, null);
        } else if (windowSize.y > windowSize.x / f16) {
            linkedHashMap = new LinkedHashMap();
            int i19 = windowSize.x;
            int i26 = windowSize.y;
            float f27 = i26;
            float f28 = f16 * f27;
            int i27 = (int) ((f28 - i19) / 2);
            if ((linkedList != null ? linkedList.size() : 0) > 0) {
                if (linkedList != null) {
                    Iterator it6 = linkedList.iterator();
                    while (it6.hasNext()) {
                        l92.a aVar2 = (l92.a) it6.next();
                        l92.h hVar2 = aVar2.f296807b;
                        float f29 = hVar2.f13002a;
                        float f36 = hVar2.f13003b;
                        linkedHashMap.put(aVar2.b(), new Rect(((int) (f29 * f28)) - i27, (int) (f36 * f27), ((int) ((f29 + hVar2.f13004c) * f28)) - i27, (int) ((f36 + hVar2.f13005d) * f27)));
                        it6 = it6;
                        str11 = str11;
                    }
                }
                str8 = str11;
            } else {
                str8 = "FinderLiveMicRatioUtil";
                linkedHashMap.put(anchorUid, new Rect(0, 0, i19, i26));
            }
            m2.j(str8, "genMicFocusRectMapFixedByHeight windowWidth:" + i19 + " windowHeight:" + i26 + " realVideoWidth:" + f28 + " leftOffestMargin: " + i27 + " videoRate:" + f16, null);
        } else {
            String str16 = "FinderLiveMicRatioUtil";
            linkedHashMap = new LinkedHashMap();
            int i28 = windowSize.x;
            int i29 = windowSize.y;
            float f37 = i28;
            float f38 = f37 / f16;
            int i36 = (int) ((f38 - i29) / 2);
            if ((linkedList != null ? linkedList.size() : 0) > 0) {
                if (linkedList != null) {
                    Iterator it7 = linkedList.iterator();
                    while (it7.hasNext()) {
                        l92.a aVar3 = (l92.a) it7.next();
                        l92.h hVar3 = aVar3.f296807b;
                        float f39 = hVar3.f13002a;
                        Iterator it8 = it7;
                        float f46 = hVar3.f13003b;
                        linkedHashMap.put(aVar3.b(), new Rect((int) (f39 * f37), ((int) (f46 * f38)) - i36, (int) ((f39 + hVar3.f13004c) * f37), ((int) ((f46 + hVar3.f13005d) * f38)) - i36));
                        it7 = it8;
                        str16 = str16;
                        str12 = str12;
                        str9 = str9;
                    }
                }
                str5 = str16;
                str6 = str9;
                str7 = str12;
            } else {
                str5 = str16;
                str6 = " topOffestMargin: ";
                str7 = " videoRate:";
                linkedHashMap.put(anchorUid, new Rect(0, 0, i28, i29));
            }
            m2.j(str5, "genMicFocusRectMapFixedByWidth windowWidth:" + i28 + " windowHeight:" + i29 + " realVideoHeight:" + f38 + str6 + i36 + str7 + f16, null);
        }
        return linkedHashMap;
    }

    public final LinkedHashMap d(tb2.e buContext, Point windowSize, LinkedList linkedList, float f16, l renderMode) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(windowSize, "windowSize");
        kotlin.jvm.internal.o.g(renderMode, "renderMode");
        String str = ((x0) buContext.a(x0.class)).f444316p.f411178n;
        if (str == null) {
            str = "";
        }
        return c(str, windowSize, linkedList, f16, renderMode);
    }

    public final LinkedList e(JSONObject jSONObject, xd2.p pVar, di5.l userFilterBlock) {
        String str;
        String strOptString;
        Float fE;
        String strOptString2;
        Float fE2;
        String strOptString3;
        Float fE3;
        String strOptString4;
        Float fE4;
        String strOptString5;
        Float fE5;
        String strOptString6;
        Float fE6;
        String strOptString7;
        Float fE7;
        String strOptString8;
        Float fE8;
        String strOptString9;
        Float fE9;
        String strOptString10;
        Float fE10;
        String strOptString11;
        Float fE11;
        String strOptString12;
        Float fE12;
        kotlin.jvm.internal.o.g(userFilterBlock, "userFilterBlock");
        LinkedList linkedList = new LinkedList();
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray("list") : null;
        String str2 = "i";
        JSONArray jSONArrayOptJSONArray2 = jSONObject != null ? jSONObject.optJSONArray("gl") : null;
        linkedList.add(new l92.a(pVar, new l92.h((jSONObject == null || (strOptString12 = jSONObject.optString("x")) == null || (fE12 = g0.e(strOptString12)) == null) ? 0.0f : fE12.floatValue(), (jSONObject == null || (strOptString11 = jSONObject.optString("y")) == null || (fE11 = g0.e(strOptString11)) == null) ? 0.0f : fE11.floatValue(), (jSONObject == null || (strOptString10 = jSONObject.optString("w")) == null || (fE10 = g0.e(strOptString10)) == null) ? 0.0f : fE10.floatValue(), (jSONObject == null || (strOptString9 = jSONObject.optString("h")) == null || (fE9 = g0.e(strOptString9)) == null) ? 0.0f : fE9.floatValue(), jSONObject != null ? jSONObject.optInt("i") : 0, 0, 0, false, 0, 0, 0L, 1888, null)));
        if ((jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0) > 0) {
            LinkedList linkedList2 = new LinkedList();
            int length = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0;
            int i16 = 0;
            while (i16 < length) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optJSONObject(i16) : null;
                float fFloatValue = (jSONObjectOptJSONObject == null || (strOptString8 = jSONObjectOptJSONObject.optString("x")) == null || (fE8 = g0.e(strOptString8)) == null) ? 0.0f : fE8.floatValue();
                float fFloatValue2 = (jSONObjectOptJSONObject == null || (strOptString7 = jSONObjectOptJSONObject.optString("y")) == null || (fE7 = g0.e(strOptString7)) == null) ? 0.0f : fE7.floatValue();
                float fFloatValue3 = (jSONObjectOptJSONObject == null || (strOptString6 = jSONObjectOptJSONObject.optString("w")) == null || (fE6 = g0.e(strOptString6)) == null) ? 0.0f : fE6.floatValue();
                float fFloatValue4 = (jSONObjectOptJSONObject == null || (strOptString5 = jSONObjectOptJSONObject.optString("h")) == null || (fE5 = g0.e(strOptString5)) == null) ? 0.0f : fE5.floatValue();
                String strOptString13 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(DownloadInfo.UID) : null;
                int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("us") : 0;
                String str3 = str2;
                int iOptInt2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt(str3) : 0;
                long jOptLong = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optLong("mt") : 0L;
                if (strOptString13 == null) {
                    strOptString13 = "";
                }
                xd2.p pVar2 = (xd2.p) userFilterBlock.invoke(strOptString13);
                if (pVar2 != null) {
                    pVar2.f422740v = iOptInt;
                    linkedList2.add(new l92.a(pVar2, new l92.h(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, iOptInt2, 0, 0, false, iOptInt, 0, jOptLong, SdkInfo.ErrCode.kErrCodeNotFound, null)));
                }
                i16++;
                str2 = str3;
            }
            str = str2;
            linkedList.addAll(linkedList2);
        } else {
            str = str2;
        }
        if ((jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.length() : 0) > 0) {
            StringBuilder sb6 = new StringBuilder("genMicGrabModeDataList glListSize: ");
            sb6.append(jSONArrayOptJSONArray2 != null ? Integer.valueOf(jSONArrayOptJSONArray2.length()) : null);
            sb6.append(' ');
            m2.j("FinderLiveMicRatioUtil", sb6.toString(), null);
            LinkedList linkedList3 = new LinkedList();
            int length2 = jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.length() : 0;
            int i17 = 0;
            while (i17 < length2) {
                JSONArray jSONArray = jSONArrayOptJSONArray2;
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2 != null ? jSONArray.optJSONObject(i17) : null;
                linkedList3.add(new l92.a(null, new l92.h((jSONObjectOptJSONObject2 == null || (strOptString4 = jSONObjectOptJSONObject2.optString("x")) == null || (fE4 = g0.e(strOptString4)) == null) ? 0.0f : fE4.floatValue(), (jSONObjectOptJSONObject2 == null || (strOptString3 = jSONObjectOptJSONObject2.optString("y")) == null || (fE3 = g0.e(strOptString3)) == null) ? 0.0f : fE3.floatValue(), (jSONObjectOptJSONObject2 == null || (strOptString2 = jSONObjectOptJSONObject2.optString("w")) == null || (fE2 = g0.e(strOptString2)) == null) ? 0.0f : fE2.floatValue(), (jSONObjectOptJSONObject2 == null || (strOptString = jSONObjectOptJSONObject2.optString("h")) == null || (fE = g0.e(strOptString)) == null) ? 0.0f : fE.floatValue(), jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optInt(str) : 0, 0, 0, true, 0, jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optInt("st") : 0, 0L, 1376, null)));
                i17++;
                jSONArrayOptJSONArray2 = jSONArray;
            }
            linkedList.addAll(linkedList3);
        }
        if (linkedList.size() > 1) {
            ph5.g0.t(linkedList, new o());
        }
        return linkedList;
    }

    public final LinkedList f(JSONObject jSONObject) {
        String strOptString;
        Float fE;
        String strOptString2;
        Float fE2;
        String strOptString3;
        Float fE3;
        String strOptString4;
        Float fE4;
        LinkedList linkedList = new LinkedList();
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray("hl") : null;
        int length = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0;
        for (int i16 = 0; i16 < length; i16++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optJSONObject(i16) : null;
            float fFloatValue = 0.0f;
            float fFloatValue2 = (jSONObjectOptJSONObject == null || (strOptString4 = jSONObjectOptJSONObject.optString("x")) == null || (fE4 = g0.e(strOptString4)) == null) ? 0.0f : fE4.floatValue();
            float fFloatValue3 = (jSONObjectOptJSONObject == null || (strOptString3 = jSONObjectOptJSONObject.optString("y")) == null || (fE3 = g0.e(strOptString3)) == null) ? 0.0f : fE3.floatValue();
            float fFloatValue4 = (jSONObjectOptJSONObject == null || (strOptString2 = jSONObjectOptJSONObject.optString("w")) == null || (fE2 = g0.e(strOptString2)) == null) ? 0.0f : fE2.floatValue();
            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("h")) != null && (fE = g0.e(strOptString)) != null) {
                fFloatValue = fE.floatValue();
            }
            linkedList.add(new l92.g(fFloatValue2, fFloatValue3, fFloatValue4, fFloatValue));
        }
        return linkedList;
    }

    public final LinkedList g(JSONObject jSONObject, xd2.p pVar, di5.l userFilterBlock) {
        LinkedList linkedList;
        LinkedList linkedList2;
        int length;
        int i16;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        Float fE;
        String strOptString2;
        Float fE2;
        String strOptString3;
        Float fE3;
        String strOptString4;
        Float fE4;
        String strOptString5;
        Float fE5;
        String strOptString6;
        Float fE6;
        String strOptString7;
        Float fE7;
        String strOptString8;
        Float fE8;
        kotlin.jvm.internal.o.g(userFilterBlock, "userFilterBlock");
        LinkedList linkedList3 = new LinkedList();
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray("list") : null;
        if ((jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0) > 0) {
            float fFloatValue = (jSONObject == null || (strOptString8 = jSONObject.optString("x")) == null || (fE8 = g0.e(strOptString8)) == null) ? 0.0f : fE8.floatValue();
            float fFloatValue2 = (jSONObject == null || (strOptString7 = jSONObject.optString("y")) == null || (fE7 = g0.e(strOptString7)) == null) ? 0.0f : fE7.floatValue();
            float fFloatValue3 = (jSONObject == null || (strOptString6 = jSONObject.optString("w")) == null || (fE6 = g0.e(strOptString6)) == null) ? 0.0f : fE6.floatValue();
            float fFloatValue4 = (jSONObject == null || (strOptString5 = jSONObject.optString("h")) == null || (fE5 = g0.e(strOptString5)) == null) ? 0.0f : fE5.floatValue();
            int iOptInt = jSONObject != null ? jSONObject.optInt("f") : 0;
            int iOptInt2 = jSONObject != null ? jSONObject.optInt("z") : 0;
            String str = "i";
            int iOptInt3 = jSONObject != null ? jSONObject.optInt("i") : 0;
            LinkedList linkedList4 = new LinkedList();
            if (jSONArrayOptJSONArray != null) {
                linkedList2 = linkedList3;
                length = jSONArrayOptJSONArray.length();
            } else {
                linkedList2 = linkedList3;
                length = 0;
            }
            int i17 = 0;
            while (i17 < length) {
                if (jSONArrayOptJSONArray != null) {
                    i16 = length;
                    jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i17);
                } else {
                    i16 = length;
                    jSONObjectOptJSONObject = null;
                }
                float fFloatValue5 = (jSONObjectOptJSONObject == null || (strOptString4 = jSONObjectOptJSONObject.optString("x")) == null || (fE4 = g0.e(strOptString4)) == null) ? 0.0f : fE4.floatValue();
                float fFloatValue6 = (jSONObjectOptJSONObject == null || (strOptString3 = jSONObjectOptJSONObject.optString("y")) == null || (fE3 = g0.e(strOptString3)) == null) ? 0.0f : fE3.floatValue();
                float fFloatValue7 = (jSONObjectOptJSONObject == null || (strOptString2 = jSONObjectOptJSONObject.optString("w")) == null || (fE2 = g0.e(strOptString2)) == null) ? 0.0f : fE2.floatValue();
                float fFloatValue8 = (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("h")) == null || (fE = g0.e(strOptString)) == null) ? 0.0f : fE.floatValue();
                int iOptInt4 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("f") : 0;
                int iOptInt5 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("z") : 0;
                int iOptInt6 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt(str) : 0;
                String str2 = str;
                long jOptLong = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optLong("mt") : 0L;
                String strOptString9 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(DownloadInfo.UID) : null;
                JSONArray jSONArray = jSONArrayOptJSONArray;
                int iOptInt7 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("us") : 0;
                if (strOptString9 == null) {
                    strOptString9 = "";
                }
                xd2.p pVar2 = (xd2.p) userFilterBlock.invoke(strOptString9);
                if (pVar2 != null) {
                    pVar2.f422740v = iOptInt7;
                    linkedList4.add(new l92.a(pVar2, new l92.h(fFloatValue5, fFloatValue6, fFloatValue7, fFloatValue8, iOptInt6, iOptInt5, iOptInt4, false, iOptInt7, 0, jOptLong, 640, null)));
                }
                i17++;
                length = i16;
                str = str2;
                jSONArrayOptJSONArray = jSONArray;
            }
            if (linkedList4.size() > 0) {
                linkedList = linkedList2;
                linkedList.add(new l92.a(pVar, new l92.h(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, iOptInt3, iOptInt2, iOptInt, false, 0, 0, 0L, 1920, null)));
                linkedList.addAll(linkedList4);
            } else {
                linkedList = linkedList2;
                linkedList.add(new l92.a(pVar, new l92.h(0.0f, 0.0f, 1.0f, 1.0f, iOptInt3, 0, 0, false, 0, 0, 0L, 2016, null)));
            }
        } else {
            linkedList = linkedList3;
            m2.j("FinderLiveMicRatioUtil", "genMicDataList add anchorLinkMicUser default ", null);
            linkedList.add(new l92.a(pVar, new l92.h(0.0f, 0.0f, 1.0f, 1.0f, 1, 0, 0, false, 0, 0, 0L, 2016, null)));
        }
        if (linkedList.size() > 1) {
            ph5.g0.t(linkedList, new p());
        }
        return linkedList;
    }

    public final LinkedList h(JSONObject jSONObject, xd2.p pVar, di5.l userFilterBlock) {
        kotlin.jvm.internal.o.g(userFilterBlock, "userFilterBlock");
        LinkedList linkedList = new LinkedList();
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray("list") : null;
        JSONArray jSONArrayOptJSONArray2 = jSONObject != null ? jSONObject.optJSONArray("sl") : null;
        linkedList.add(new l92.a(pVar, new l92.h(0.0f, 0.0f, 0.0f, 0.0f, jSONObject != null ? jSONObject.optInt("i") : 0, 0, 0, false, 0, 0, 0L, 1888, null)));
        if ((jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0) > 0) {
            LinkedList linkedList2 = new LinkedList();
            int length = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0;
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optJSONObject(i16) : null;
                String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(DownloadInfo.UID) : null;
                int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("us") : 0;
                int iOptInt2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("i") : 0;
                if (strOptString == null) {
                    strOptString = "";
                }
                xd2.p pVar2 = (xd2.p) userFilterBlock.invoke(strOptString);
                if (pVar2 != null) {
                    pVar2.f422740v = iOptInt;
                    linkedList2.add(new l92.a(pVar2, new l92.h(0.0f, 0.0f, 0.0f, 0.0f, iOptInt2, 0, 0, false, iOptInt, 0, 0L, 1632, null)));
                } else {
                    linkedList2.add(new l92.a(null, new l92.h(0.0f, 0.0f, 0.0f, 0.0f, iOptInt2, 0, 0, true, 0, 0, 0L, 1888, null)));
                }
            }
            linkedList.addAll(linkedList2);
        }
        if ((jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.length() : 0) > 0) {
            StringBuilder sb6 = new StringBuilder("genMultiVoiceModeDataList gsListSize: ");
            sb6.append(jSONArrayOptJSONArray2 != null ? Integer.valueOf(jSONArrayOptJSONArray2.length()) : null);
            sb6.append(' ');
            m2.j("FinderLiveMicRatioUtil", sb6.toString(), null);
            LinkedList linkedList3 = new LinkedList();
            int length2 = jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.length() : 0;
            for (int i17 = 0; i17 < length2; i17++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.optJSONObject(i17) : null;
                linkedList3.add(new l92.a(null, new l92.h(0.0f, 0.0f, 0.0f, 0.0f, jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optInt("i") : 0, 0, 0, true, 0, 0, 0L, 1888, null)));
            }
            linkedList.addAll(linkedList3);
        }
        if (linkedList.size() > 1) {
            ph5.g0.t(linkedList, new q());
        }
        return linkedList;
    }

    public final String i(LinkedList dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        Iterator it = dataList.iterator();
        while (it.hasNext()) {
            l92.a aVar = (l92.a) it.next();
            if (aVar.f296807b.f296837g == 1) {
                return aVar.b();
            }
        }
        return "";
    }

    public final LinkedList j(LinkedList dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : dataList) {
            if (true ^ ((l92.a) obj).f296807b.f296838h) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((l92.a) it.next()).f296807b.f296835e));
        }
        if (arrayList2.size() >= 8) {
            return linkedList;
        }
        if (!arrayList2.contains(2) && !arrayList2.contains(3)) {
            linkedList.add(new oa2.h(new PointF(0.75f, 0.0f), new PointF(0.75f, 0.25f)));
        }
        if (!arrayList2.contains(4) && !arrayList2.contains(5)) {
            linkedList.add(new oa2.h(new PointF(0.75f, 0.25f), new PointF(0.75f, 0.5f)));
        }
        if (!arrayList2.contains(1) && !arrayList2.contains(4)) {
            linkedList.add(new oa2.h(new PointF(0.5f, 0.25f), new PointF(0.75f, 0.25f)));
        }
        if (!arrayList2.contains(3) && !arrayList2.contains(5)) {
            linkedList.add(new oa2.h(new PointF(0.75f, 0.25f), new PointF(1.0f, 0.25f)));
        }
        if (!arrayList2.contains(6) && !arrayList2.contains(7)) {
            linkedList.add(new oa2.h(new PointF(0.75f, 0.5f), new PointF(0.75f, 0.75f)));
        }
        if (!arrayList2.contains(4) && !arrayList2.contains(6)) {
            linkedList.add(new oa2.h(new PointF(0.5f, 0.5f), new PointF(0.75f, 0.5f)));
        }
        if (!arrayList2.contains(5) && !arrayList2.contains(7)) {
            linkedList.add(new oa2.h(new PointF(0.75f, 0.5f), new PointF(1.0f, 0.5f)));
        }
        if (!arrayList2.contains(8) && !arrayList2.contains(9)) {
            linkedList.add(new oa2.h(new PointF(0.75f, 0.75f), new PointF(0.75f, 1.0f)));
        }
        if (!arrayList2.contains(6) && !arrayList2.contains(8)) {
            linkedList.add(new oa2.h(new PointF(0.5f, 0.75f), new PointF(0.75f, 0.75f)));
        }
        if (!arrayList2.contains(7) && !arrayList2.contains(9)) {
            linkedList.add(new oa2.h(new PointF(0.75f, 0.75f), new PointF(1.0f, 0.75f)));
        }
        return linkedList;
    }

    public final LinkedList k(LinkedList dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : dataList) {
            if (true ^ ((l92.a) obj).f296807b.f296838h) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((l92.a) it.next()).f296807b.f296835e));
        }
        if (arrayList2.size() >= 8) {
            return linkedList;
        }
        if (!arrayList2.contains(1) && !arrayList2.contains(2)) {
            linkedList.add(new oa2.h(new PointF(0.33333334f, 0.0f), new PointF(0.33333334f, 0.33333334f)));
        }
        if (!arrayList2.contains(2) && !arrayList2.contains(3)) {
            linkedList.add(new oa2.h(new PointF(0.6666667f, 0.0f), new PointF(0.6666667f, 0.33333334f)));
        }
        if (!arrayList2.contains(4) && !arrayList2.contains(5)) {
            linkedList.add(new oa2.h(new PointF(0.33333334f, 0.33333334f), new PointF(0.33333334f, 0.6666667f)));
        }
        if (!arrayList2.contains(5) && !arrayList2.contains(6)) {
            linkedList.add(new oa2.h(new PointF(0.6666667f, 0.33333334f), new PointF(0.6666667f, 0.6666667f)));
        }
        if (!arrayList2.contains(1) && !arrayList2.contains(4)) {
            linkedList.add(new oa2.h(new PointF(0.0f, 0.33333334f), new PointF(0.33333334f, 0.33333334f)));
        }
        if (!arrayList2.contains(2) && !arrayList2.contains(5)) {
            linkedList.add(new oa2.h(new PointF(0.33333334f, 0.33333334f), new PointF(0.6666667f, 0.33333334f)));
        }
        if (!arrayList2.contains(3) && !arrayList2.contains(6)) {
            linkedList.add(new oa2.h(new PointF(0.6666667f, 0.33333334f), new PointF(1.0f, 0.33333334f)));
        }
        if (!arrayList2.contains(7) && !arrayList2.contains(8)) {
            linkedList.add(new oa2.h(new PointF(0.33333334f, 0.6666667f), new PointF(0.33333334f, 1.0f)));
        }
        if (!arrayList2.contains(8) && !arrayList2.contains(9)) {
            linkedList.add(new oa2.h(new PointF(0.6666667f, 0.6666667f), new PointF(0.6666667f, 1.0f)));
        }
        if (!arrayList2.contains(4) && !arrayList2.contains(7)) {
            linkedList.add(new oa2.h(new PointF(0.0f, 0.6666667f), new PointF(0.33333334f, 0.6666667f)));
        }
        if (!arrayList2.contains(5) && !arrayList2.contains(8)) {
            linkedList.add(new oa2.h(new PointF(0.33333334f, 0.6666667f), new PointF(0.6666667f, 0.6666667f)));
        }
        if (!arrayList2.contains(6) && !arrayList2.contains(9)) {
            linkedList.add(new oa2.h(new PointF(0.6666667f, 0.6666667f), new PointF(1.0f, 0.6666667f)));
        }
        return linkedList;
    }

    public final RectF[] l(int i16, int i17, int i18, int i19, LinkedList dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        int i26 = 0;
        if (!((i16 == 0 && i18 == 0) || i16 == 1) || (i19 != 4 && i19 != 5 && i19 != 6)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : dataList) {
            l92.a aVar = (l92.a) obj;
            if ((aVar.f296806a == null || aVar.f296807b.f296838h) ? false : true) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        RectF[] rectFArr = new RectF[size];
        for (int i27 = 0; i27 < size; i27++) {
            rectFArr[i27] = new RectF();
        }
        for (Object obj2 : arrayList) {
            int i28 = i26 + 1;
            if (i26 < 0) {
                c0.p();
                throw null;
            }
            l92.h hVar = ((l92.a) obj2).f296807b;
            float f16 = hVar.f13002a;
            float f17 = hVar.f13003b;
            rectFArr[i26] = new RectF(f16, f17, hVar.f13004c + f16, hVar.f13005d + f17);
            i26 = i28;
        }
        return rectFArr;
    }

    public final float m(float f16, Point curWindowSize, int i16) {
        kotlin.jvm.internal.o.g(curWindowSize, "curWindowSize");
        if (f16 == 1.0f) {
            return 0.0f;
        }
        Float fValueOf = Float.valueOf((is4.a.b(a3.f181960a, 172) * f16) - ((curWindowSize.y - (is4.a.b(a3.f181960a, i16 == 5 ? 359 : 299) * f16)) / 2));
        if (!(fValueOf.floatValue() >= 0.0f)) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            return fValueOf.floatValue();
        }
        return 0.0f;
    }
}
