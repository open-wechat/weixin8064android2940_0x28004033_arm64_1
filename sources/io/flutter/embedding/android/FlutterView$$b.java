package io.flutter.embedding.android;

import android.view.textservice.SpellCheckerInfo;
import java.util.function.Predicate;

/* loaded from: classes12.dex */
public final /* synthetic */ class FlutterView$$b implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return FlutterView.lambda$sendUserSettingsToFlutter$1((SpellCheckerInfo) obj);
    }
}
