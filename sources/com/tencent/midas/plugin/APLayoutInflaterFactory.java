package com.tencent.midas.plugin;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class APLayoutInflaterFactory implements LayoutInflater.Factory2 {
    private final HashMap<String, Constructor<? extends View>> constructorMap = new HashMap<>();
    private final Class<?>[] constructorSign = {Context.class, AttributeSet.class};
    private final Object[] constructorArgs = new Object[2];

    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082 A[Catch: all -> 0x0067, TryCatch #6 {all -> 0x0067, blocks: (B:10:0x0030, B:11:0x003e, B:18:0x0053, B:25:0x006c, B:29:0x0086, B:30:0x0093, B:28:0x0082, B:32:0x0095, B:33:0x00b5, B:35:0x00b7, B:36:0x00d7, B:38:0x00d9, B:39:0x00f7), top: B:48:0x002e, inners: #6 }] */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View onCreateView(android.view.View r8, java.lang.String r9, android.content.Context r10, android.util.AttributeSet r11) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.midas.plugin.APLayoutInflaterFactory.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
