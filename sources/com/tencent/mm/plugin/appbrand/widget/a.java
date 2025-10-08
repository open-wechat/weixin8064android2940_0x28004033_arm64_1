package com.tencent.mm.plugin.appbrand.widget;

import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Movie;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import java.io.IOException;
import java.io.InputStream;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes11.dex */
public abstract class a extends Resources {

    /* renamed from: a, reason: collision with root package name */
    public final Resources f85767a;

    public a(Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.f85767a = resources;
    }

    public final int a(int i16) {
        return super.getDimensionPixelOffset(i16);
    }

    public final int b(int i16) {
        return super.getDimensionPixelSize(i16);
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getAnimation(int i16) {
        return this.f85767a.getAnimation(i16);
    }

    @Override // android.content.res.Resources
    public boolean getBoolean(int i16) {
        return this.f85767a.getBoolean(i16);
    }

    @Override // android.content.res.Resources
    public int getColor(int i16, Resources.Theme theme) {
        return this.f85767a.getColor(i16, theme);
    }

    @Override // android.content.res.Resources
    public ColorStateList getColorStateList(int i16, Resources.Theme theme) {
        return this.f85767a.getColorStateList(i16, theme);
    }

    @Override // android.content.res.Resources
    public Configuration getConfiguration() {
        return this.f85767a.getConfiguration();
    }

    @Override // android.content.res.Resources
    public float getDimension(int i16) {
        return this.f85767a.getDimension(i16);
    }

    @Override // android.content.res.Resources
    public DisplayMetrics getDisplayMetrics() {
        return this.f85767a.getDisplayMetrics();
    }

    @Override // android.content.res.Resources
    public float getFraction(int i16, int i17, int i18) {
        return this.f85767a.getFraction(i16, i17, i18);
    }

    @Override // android.content.res.Resources
    public int getIdentifier(String str, String str2, String str3) {
        return this.f85767a.getIdentifier(str, str2, str3);
    }

    @Override // android.content.res.Resources
    public int[] getIntArray(int i16) {
        return this.f85767a.getIntArray(i16);
    }

    @Override // android.content.res.Resources
    public int getInteger(int i16) {
        return this.f85767a.getInteger(i16);
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getLayout(int i16) {
        return this.f85767a.getLayout(i16);
    }

    @Override // android.content.res.Resources
    public Movie getMovie(int i16) {
        return this.f85767a.getMovie(i16);
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int i16, int i17, Object... objArr) {
        return this.f85767a.getQuantityString(i16, i17, objArr);
    }

    @Override // android.content.res.Resources
    public CharSequence getQuantityText(int i16, int i17) {
        return this.f85767a.getQuantityText(i16, i17);
    }

    @Override // android.content.res.Resources
    public String getResourceEntryName(int i16) {
        return this.f85767a.getResourceEntryName(i16);
    }

    @Override // android.content.res.Resources
    public String getResourceName(int i16) {
        return this.f85767a.getResourceName(i16);
    }

    @Override // android.content.res.Resources
    public String getResourcePackageName(int i16) {
        return this.f85767a.getResourcePackageName(i16);
    }

    @Override // android.content.res.Resources
    public String getResourceTypeName(int i16) {
        return this.f85767a.getResourceTypeName(i16);
    }

    @Override // android.content.res.Resources
    public String getString(int i16) {
        return this.f85767a.getString(i16);
    }

    @Override // android.content.res.Resources
    public String[] getStringArray(int i16) {
        return this.f85767a.getStringArray(i16);
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int i16) {
        return this.f85767a.getText(i16);
    }

    @Override // android.content.res.Resources
    public CharSequence[] getTextArray(int i16) {
        return this.f85767a.getTextArray(i16);
    }

    @Override // android.content.res.Resources
    public void getValue(int i16, TypedValue typedValue, boolean z16) throws Resources.NotFoundException {
        this.f85767a.getValue(i16, typedValue, z16);
    }

    @Override // android.content.res.Resources
    public void getValueForDensity(int i16, int i17, TypedValue typedValue, boolean z16) throws Resources.NotFoundException {
        this.f85767a.getValueForDensity(i16, i17, typedValue, z16);
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getXml(int i16) {
        return this.f85767a.getXml(i16);
    }

    @Override // android.content.res.Resources
    public TypedArray obtainAttributes(AttributeSet attributeSet, int[] iArr) {
        return this.f85767a.obtainAttributes(attributeSet, iArr);
    }

    @Override // android.content.res.Resources
    public TypedArray obtainTypedArray(int i16) {
        return this.f85767a.obtainTypedArray(i16);
    }

    @Override // android.content.res.Resources
    public InputStream openRawResource(int i16) {
        return this.f85767a.openRawResource(i16);
    }

    @Override // android.content.res.Resources
    public AssetFileDescriptor openRawResourceFd(int i16) {
        return this.f85767a.openRawResourceFd(i16);
    }

    @Override // android.content.res.Resources
    public void parseBundleExtra(String str, AttributeSet attributeSet, Bundle bundle) throws XmlPullParserException {
        this.f85767a.parseBundleExtra(str, attributeSet, bundle);
    }

    @Override // android.content.res.Resources
    public void parseBundleExtras(XmlResourceParser xmlResourceParser, Bundle bundle) throws XmlPullParserException, IOException {
        this.f85767a.parseBundleExtras(xmlResourceParser, bundle);
    }

    @Override // android.content.res.Resources
    public void updateConfiguration(Configuration configuration, DisplayMetrics displayMetrics) {
        super.updateConfiguration(configuration, displayMetrics);
        Resources resources = this.f85767a;
        if (resources != null) {
            resources.updateConfiguration(configuration, displayMetrics);
        }
    }

    @Override // android.content.res.Resources
    public int getColor(int i16) {
        return this.f85767a.getColor(i16);
    }

    @Override // android.content.res.Resources
    public ColorStateList getColorStateList(int i16) {
        return this.f85767a.getColorStateList(i16);
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int i16, int i17) {
        return this.f85767a.getQuantityString(i16, i17);
    }

    @Override // android.content.res.Resources
    public String getString(int i16, Object... objArr) {
        return this.f85767a.getString(i16, objArr);
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int i16, CharSequence charSequence) {
        return this.f85767a.getText(i16, charSequence);
    }

    @Override // android.content.res.Resources
    public void getValue(String str, TypedValue typedValue, boolean z16) throws Resources.NotFoundException {
        this.f85767a.getValue(str, typedValue, z16);
    }

    @Override // android.content.res.Resources
    public InputStream openRawResource(int i16, TypedValue typedValue) {
        return this.f85767a.openRawResource(i16, typedValue);
    }
}
