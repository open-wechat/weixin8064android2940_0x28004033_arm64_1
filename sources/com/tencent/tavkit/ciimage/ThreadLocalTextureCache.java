package com.tencent.tavkit.ciimage;

import com.tencent.tav.coremedia.TextureInfo;
import com.tencent.tav.decoder.logger.Logger;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class ThreadLocalTextureCache {
    private static final ThreadLocal<ThreadLocalTextureCache> TEXTURE_CACHE = new ThreadLocal<ThreadLocalTextureCache>() { // from class: com.tencent.tavkit.ciimage.ThreadLocalTextureCache.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public ThreadLocalTextureCache initialValue() {
            return new ThreadLocalTextureCache();
        }
    };
    private final String TAG;
    private final HashMap<String, TextureInfo> textureCache;

    public static ThreadLocalTextureCache getInstance() {
        return TEXTURE_CACHE.get();
    }

    public synchronized TextureInfo getTextureInfo(String str) {
        return this.textureCache.get(str);
    }

    public synchronized void putTextureInfo(String str, TextureInfo textureInfo) {
        Logger.d(this.TAG, "putTextureInfo() called with: key = [" + str + "], textureInfo = [" + textureInfo + "]");
        this.textureCache.put(str, textureInfo);
    }

    public synchronized void release() {
        Logger.d(this.TAG, "release() called, textureCache = " + this.textureCache);
        Iterator<TextureInfo> it = this.textureCache.values().iterator();
        while (it.hasNext()) {
            it.next().release();
        }
        this.textureCache.clear();
    }

    public synchronized void remove(String str) {
        this.textureCache.remove(str);
    }

    private ThreadLocalTextureCache() {
        String str = "ThreadLocalTextureCache@" + Integer.toHexString(hashCode());
        this.TAG = str;
        Logger.d(str, "ThreadLocalTextureCache() called, thread = " + Thread.currentThread().getName());
        this.textureCache = new HashMap<>();
    }
}
