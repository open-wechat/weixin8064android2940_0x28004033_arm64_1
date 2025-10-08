package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* loaded from: classes11.dex */
final class zzf implements DynamiteModule.VersionPolicy {
    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context context, String str, DynamiteModule.VersionPolicy.IVersions iVersions) {
        int i16;
        DynamiteModule.VersionPolicy.SelectionResult selectionResult = new DynamiteModule.VersionPolicy.SelectionResult();
        selectionResult.localVersion = iVersions.getLocalVersion(context, str);
        int remoteVersion = iVersions.getRemoteVersion(context, str, true);
        selectionResult.remoteVersion = remoteVersion;
        int i17 = selectionResult.localVersion;
        if (i17 == 0 && remoteVersion == 0) {
            i16 = 0;
        } else {
            if (remoteVersion >= i17) {
                selectionResult.selection = 1;
                return selectionResult;
            }
            i16 = -1;
        }
        selectionResult.selection = i16;
        return selectionResult;
    }
}
