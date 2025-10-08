package com.tencent.tav.extractor.wrapper;

import com.tencent.tav.extractor.AssetExtractor;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class ExtractorWrapperPool {
    private static final HashMap<String, ExtractorWrapper> extractorHashMap = new HashMap<>();

    public static synchronized void clear() {
        extractorHashMap.clear();
    }

    public static synchronized boolean contains(String str) {
        return extractorHashMap.containsKey(str);
    }

    public static synchronized void fillIn(String str, AssetExtractor assetExtractor) {
        ExtractorWrapper extractorWrapper = get(str);
        extractorWrapper.checkAndLoad(assetExtractor);
        assetExtractor.setSize(extractorWrapper.getVideoSize());
        assetExtractor.setDuration(extractorWrapper.getDuration());
        assetExtractor.setPreferRotation(extractorWrapper.getPreferRotation());
    }

    public static synchronized ExtractorWrapper get(String str) {
        ExtractorWrapper extractorWrapper;
        HashMap<String, ExtractorWrapper> map = extractorHashMap;
        extractorWrapper = map.get(str);
        if (extractorWrapper == null) {
            extractorWrapper = new ExtractorWrapper(str);
        }
        map.put(str, extractorWrapper);
        return extractorWrapper;
    }

    public static synchronized void load(String str) {
        AssetExtractor assetExtractor = new AssetExtractor();
        assetExtractor.setDataSource(str);
        get(str).checkAndLoad(assetExtractor);
    }

    public static synchronized void put(ExtractorWrapper extractorWrapper) {
        extractorHashMap.put(extractorWrapper.getVideoPath(), extractorWrapper);
    }

    public static synchronized void load(AssetExtractor assetExtractor) {
        get(assetExtractor.getSourcePath()).checkAndLoad(assetExtractor);
    }
}
