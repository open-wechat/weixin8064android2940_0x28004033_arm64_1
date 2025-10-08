package com.tencent.mm.sdk.platformtools;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public abstract class c2 {
    public static boolean a(Intent intent) {
        if (intent != null) {
            try {
                intent.hasExtra(String.format("%s_wx", Long.valueOf(System.currentTimeMillis())));
            } catch (Exception e16) {
                m2.n("MicroMsg.IntentUtil", e16, "", new Object[0]);
                return false;
            }
        }
        return true;
    }

    public static boolean b(Bundle bundle, String str, boolean z16) {
        if (bundle == null) {
            return z16;
        }
        try {
            return bundle.getBoolean(str, z16);
        } catch (Exception e16) {
            m2.e("MicroMsg.IntentUtil", "getBooleanExtra exception:%s", e16.getMessage());
            return z16;
        }
    }

    public static boolean c(Intent intent, String str, boolean z16) {
        if (intent == null) {
            return z16;
        }
        try {
            return intent.getBooleanExtra(str, z16);
        } catch (Exception e16) {
            m2.e("MicroMsg.IntentUtil", "getBooleanExtra exception:%s", e16.getMessage());
            return z16;
        }
    }

    public static byte[] d(Intent intent, String str) {
        if (intent == null) {
            return null;
        }
        try {
            return intent.getByteArrayExtra(str);
        } catch (Exception e16) {
            m2.e("MicroMsg.IntentUtil", "getByteArrayExtra exception:%s", e16.getMessage());
            return null;
        }
    }

    public static Bundle e(Intent intent) {
        if (intent == null) {
            return null;
        }
        try {
            return intent.getExtras();
        } catch (Exception e16) {
            m2.e("MicroMsg.IntentUtil", "getExtras exception:%s", e16.getMessage());
            return null;
        }
    }

    public static int f(Bundle bundle, String str, int i16) {
        if (bundle == null) {
            return i16;
        }
        try {
            return bundle.getInt(str, i16);
        } catch (Exception e16) {
            m2.e("MicroMsg.IntentUtil", "getIntExtra exception:%s", e16.getMessage());
            return i16;
        }
    }

    public static int g(Intent intent, String str, int i16) {
        if (intent == null) {
            return i16;
        }
        try {
            return intent.getIntExtra(str, i16);
        } catch (Exception e16) {
            m2.e("MicroMsg.IntentUtil", "getIntExtra exception:%s", e16.getMessage());
            return i16;
        }
    }

    public static long h(Bundle bundle, String str, long j16) {
        if (bundle == null) {
            return j16;
        }
        try {
            return bundle.getLong(str, j16);
        } catch (Exception e16) {
            m2.e("MicroMsg.IntentUtil", "getIntExtra exception:%s", e16.getMessage());
            return j16;
        }
    }

    public static long i(Intent intent, String str, long j16) {
        if (intent == null) {
            return j16;
        }
        try {
            return intent.getLongExtra(str, j16);
        } catch (Exception e16) {
            m2.e("MicroMsg.IntentUtil", "getIntExtra exception:%s", e16.getMessage());
            return j16;
        }
    }

    public static Parcelable j(Intent intent, String str) {
        if (intent == null) {
            return null;
        }
        try {
            return intent.getParcelableExtra(str);
        } catch (Exception e16) {
            m2.e("MicroMsg.IntentUtil", "getParcelableExtra exception:%s", e16.getMessage());
            return null;
        }
    }

    public static String k(Bundle bundle, String str) {
        if (bundle == null) {
            return null;
        }
        try {
            return bundle.getString(str);
        } catch (Exception e16) {
            m2.e("MicroMsg.IntentUtil", "getStringExtra exception:%s", e16.getMessage());
            return null;
        }
    }

    public static String l(Intent intent, String str) {
        if (intent == null) {
            return null;
        }
        try {
            return intent.getStringExtra(str);
        } catch (Exception e16) {
            m2.e("MicroMsg.IntentUtil", "getStringExtra exception:%s", e16.getMessage());
            return null;
        }
    }

    public static void m(Intent intent, String str, boolean z16) {
        try {
            intent.putExtra(str, z16);
        } catch (Exception e16) {
            m2.n("MicroMsg.IntentUtil", e16, "", new Object[0]);
        }
    }
}
