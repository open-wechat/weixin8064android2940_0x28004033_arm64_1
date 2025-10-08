package com.tencent.mm.xwebutil;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes6.dex */
public class XWebMMkvWrapper implements SharedPreferences, SharedPreferences.Editor {
    private r4 mSp;

    public XWebMMkvWrapper(r4 r4Var) {
        this.mSp = r4Var;
    }

    public static SharedPreferences getMMKV(Context context, String str, int i16, boolean z16) {
        r4 r4VarI;
        if (z16) {
            r4VarI = r4.L(str);
        } else {
            r4VarI = r4.I(str, i16 == 4 ? 2 : 1, null);
        }
        if (r4VarI == null) {
            return null;
        }
        return new XWebMMkvWrapper(r4VarI);
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        this.mSp.getClass();
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        r4 r4Var = this.mSp;
        r4Var.clear();
        return r4Var;
    }

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        this.mSp.getClass();
        return true;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return this.mSp.contains(str);
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        r4 r4Var = this.mSp;
        r4Var.getClass();
        return r4Var;
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        HashMap map = new HashMap();
        String[] strArrB = this.mSp.b();
        if (strArrB == null) {
            return map;
        }
        for (String str : strArrB) {
            map.put(str, "");
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z16) {
        return this.mSp.getBoolean(str, z16);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f16) {
        return this.mSp.getFloat(str, f16);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i16) {
        return this.mSp.getInt(str, i16);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j16) {
        return this.mSp.getLong(str, j16);
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        return this.mSp.getString(str, str2);
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        return this.mSp.getStringSet(str, set);
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z16) {
        return this.mSp.putBoolean(str, z16);
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f16) {
        return this.mSp.putFloat(str, f16);
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i16) {
        return this.mSp.putInt(str, i16);
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j16) {
        return this.mSp.putLong(str, j16);
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        return this.mSp.putString(str, str2);
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        return this.mSp.putStringSet(str, set);
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.mSp.getClass();
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        r4 r4Var = this.mSp;
        r4Var.remove(str);
        return r4Var;
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.mSp.getClass();
    }
}
