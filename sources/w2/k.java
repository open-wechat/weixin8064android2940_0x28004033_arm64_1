package w2;

import java.util.List;

/* loaded from: classes12.dex */
public abstract class k {
    public static final int a(List paragraphInfoList, int i16) {
        kotlin.jvm.internal.o.g(paragraphInfoList, "paragraphInfoList");
        int size = paragraphInfoList.size() - 1;
        int i17 = 0;
        while (i17 <= size) {
            int i18 = (i17 + size) >>> 1;
            m mVar = (m) paragraphInfoList.get(i18);
            char c16 = mVar.f388571b > i16 ? (char) 1 : mVar.f388572c <= i16 ? '\uffff' : (char) 0;
            if (c16 < 0) {
                i17 = i18 + 1;
            } else {
                if (c16 <= 0) {
                    return i18;
                }
                size = i18 - 1;
            }
        }
        return -(i17 + 1);
    }

    public static final int b(List paragraphInfoList, int i16) {
        kotlin.jvm.internal.o.g(paragraphInfoList, "paragraphInfoList");
        int size = paragraphInfoList.size() - 1;
        int i17 = 0;
        while (i17 <= size) {
            int i18 = (i17 + size) >>> 1;
            m mVar = (m) paragraphInfoList.get(i18);
            char c16 = mVar.f388573d > i16 ? (char) 1 : mVar.f388574e <= i16 ? '\uffff' : (char) 0;
            if (c16 < 0) {
                i17 = i18 + 1;
            } else {
                if (c16 <= 0) {
                    return i18;
                }
                size = i18 - 1;
            }
        }
        return -(i17 + 1);
    }

    public static final int c(List paragraphInfoList, float f16) {
        kotlin.jvm.internal.o.g(paragraphInfoList, "paragraphInfoList");
        int size = paragraphInfoList.size() - 1;
        int i16 = 0;
        while (i16 <= size) {
            int i17 = (i16 + size) >>> 1;
            m mVar = (m) paragraphInfoList.get(i17);
            char c16 = mVar.f388575f > f16 ? (char) 1 : mVar.f388576g <= f16 ? '\uffff' : (char) 0;
            if (c16 < 0) {
                i16 = i17 + 1;
            } else {
                if (c16 <= 0) {
                    return i17;
                }
                size = i17 - 1;
            }
        }
        return -(i16 + 1);
    }
}
