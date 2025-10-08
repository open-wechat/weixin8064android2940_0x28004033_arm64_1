package com.google.android.gms.common.data;

import com.google.android.gms.common.data.TextFilterable;

/* loaded from: classes6.dex */
final class zze implements TextFilterable.StringFilter {
    @Override // com.google.android.gms.common.data.TextFilterable.StringFilter
    public final boolean matches(String str, String str2) {
        if (str.startsWith(str2)) {
            return true;
        }
        String strValueOf = String.valueOf(str2);
        return str.contains(strValueOf.length() != 0 ? " ".concat(strValueOf) : new String(" "));
    }
}
