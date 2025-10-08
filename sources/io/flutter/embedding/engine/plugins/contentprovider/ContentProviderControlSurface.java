package io.flutter.embedding.engine.plugins.contentprovider;

import android.content.ContentProvider;
import androidx.lifecycle.o;

/* loaded from: classes12.dex */
public interface ContentProviderControlSurface {
    void attachToContentProvider(ContentProvider contentProvider, o oVar);

    void detachFromContentProvider();
}
