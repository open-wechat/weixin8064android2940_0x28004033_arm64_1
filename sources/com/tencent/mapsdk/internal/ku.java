package com.tencent.mapsdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Set;

/* loaded from: classes11.dex */
public final class ku {
    public static SharedPreferences a(Context context, String str) {
        if (context != null) {
            return context.getSharedPreferences("TMS_".concat(String.valueOf(str)), 0);
        }
        return null;
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public SharedPreferences.Editor f31629a;

        public a(SharedPreferences.Editor editor) {
            this.f31629a = editor;
        }

        public final void a(String str, int i16) {
            this.f31629a.putInt(str, i16);
            this.f31629a.commit();
        }

        private void a(String str, boolean z16) {
            this.f31629a.putBoolean(str, z16);
            this.f31629a.commit();
        }

        private void a(String str, float f16) {
            this.f31629a.putFloat(str, f16);
            this.f31629a.commit();
        }

        private void a(String str, long j16) {
            this.f31629a.putLong(str, j16);
            this.f31629a.commit();
        }

        public final void a(String str, String str2) {
            this.f31629a.putString(str, str2);
            this.f31629a.commit();
        }

        private void a(String str, Set<String> set) {
            this.f31629a.putStringSet(str, set);
            this.f31629a.commit();
        }
    }

    private static SharedPreferences a(Context context) {
        if (context != null) {
            return context.getSharedPreferences("TMS_GLOBAL", 0);
        }
        return null;
    }

    public static a a(SharedPreferences sharedPreferences) {
        return new a(sharedPreferences.edit());
    }
}
