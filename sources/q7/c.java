package q7;

import android.content.Context;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static volatile Integer f333528a;

    public static int a(Context context) {
        long jE = b.e(context);
        int i16 = TXLiveConstants.PLAY_EVT_VOD_LOADING_END;
        if (jE != -1) {
            if (jE <= 805306368) {
                return b.d() <= 1 ? TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION : TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC;
            }
            if (jE <= 1073741824) {
                return b.b() < 1300000 ? TXLiveConstants.PLAY_EVT_CHANGE_ROTATION : TXLiveConstants.PLAY_EVT_GET_MESSAGE;
            }
            if (jE <= 1610612736) {
                return b.b() < 1800000 ? TXLiveConstants.PLAY_EVT_GET_MESSAGE : TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED;
            }
            if (jE <= 2147483648L) {
                return TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED;
            }
            if (jE <= 3221225472L) {
                return TXLiveConstants.PLAY_EVT_VOD_LOADING_END;
            }
            if (jE <= 5368709120L) {
                return TXLiveConstants.PLAY_EVT_STREAM_SWITCH_SUCC;
            }
            return 2016;
        }
        ArrayList arrayList = new ArrayList();
        int iD = b.d();
        int i17 = iD < 1 ? -1 : iD == 1 ? 2008 : iD <= 3 ? TXLiveConstants.PLAY_EVT_CHANGE_ROTATION : 2012;
        if (i17 != -1) {
            arrayList.add(Integer.valueOf(i17));
        }
        long jB = b.b();
        int i18 = jB == -1 ? -1 : jB <= 528000 ? 2008 : jB <= 620000 ? TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION : jB <= 1020000 ? TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC : jB <= 1220000 ? TXLiveConstants.PLAY_EVT_CHANGE_ROTATION : jB <= 1520000 ? 2012 : jB <= 2020000 ? TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED : 2014;
        if (i18 != -1) {
            arrayList.add(Integer.valueOf(i18));
        }
        long jE2 = b.e(context);
        if (jE2 <= 0) {
            i16 = -1;
        } else if (jE2 <= 201326592) {
            i16 = 2008;
        } else if (jE2 <= 304087040) {
            i16 = TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION;
        } else if (jE2 <= 536870912) {
            i16 = TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC;
        } else if (jE2 <= 1073741824) {
            i16 = TXLiveConstants.PLAY_EVT_CHANGE_ROTATION;
        } else if (jE2 <= 1610612736) {
            i16 = 2012;
        } else if (jE2 <= 2147483648L) {
            i16 = TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED;
        }
        if (i16 != -1) {
            arrayList.add(Integer.valueOf(i16));
        }
        if (arrayList.isEmpty()) {
            return -1;
        }
        Collections.sort(arrayList);
        if ((arrayList.size() & 1) == 1) {
            return ((Integer) arrayList.get(arrayList.size() / 2)).intValue();
        }
        int size = (arrayList.size() / 2) - 1;
        return ((Integer) arrayList.get(size)).intValue() + ((((Integer) arrayList.get(size + 1)).intValue() - ((Integer) arrayList.get(size)).intValue()) / 2);
    }

    public static int b(Context context) {
        if (f333528a == null) {
            synchronized (c.class) {
                if (f333528a == null) {
                    f333528a = Integer.valueOf(a(context));
                }
            }
        }
        return f333528a.intValue();
    }
}
